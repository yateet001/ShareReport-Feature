package com.visa.Embed.Common;

import com.visa.Embed.Interface.ISQLConnector;

import java.sql.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * Class for SQL connector.
 */
public class SQLConnector implements ISQLConnector {

    private static final String CONNECTION_STRING = SQLConstants.getConnectionString();

    /**
     * Executes a stored procedure and returns results as a List of Maps (like DataTable).
     */
    @Override
    public CompletableFuture<List<Map<String, Object>>> executeReadStoredProcedure(String spName, Map<String, Object> parameters) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = DriverManager.getConnection(CONNECTION_STRING);
                 CallableStatement stmt = buildCallableStatement(conn, spName, parameters)) {

                List<Map<String, Object>> results = new ArrayList<>();

                try (ResultSet rs = stmt.executeQuery()) {
                    ResultSetMetaData metaData = rs.getMetaData();
                    int columnCount = metaData.getColumnCount();

                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= columnCount; i++) {
                            row.put(metaData.getColumnName(i), rs.getObject(i));
                        }
                        results.add(row);
                    }
                }
                return results;
            } catch (SQLException ex) {
                throw handleSqlException(ex);
            }
        });
    }

    /**
     * Executes a stored procedure for write (INSERT/UPDATE/DELETE).
     */
    @Override
    public CompletableFuture<Integer> executeWriteStoredProcedure(String spName, Map<String, Object> parameters) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = DriverManager.getConnection(CONNECTION_STRING);
                 CallableStatement stmt = buildCallableStatement(conn, spName, parameters)) {

                stmt.registerOutParameter("ReturnValue", Types.INTEGER);

                int affected = stmt.executeUpdate();
                int returnValue = stmt.getInt("ReturnValue");

                if (affected < 0 && returnValue == 1) {
                    return 0;
                }
                return affected;
            } catch (SQLException ex) {
                throw handleSqlException(ex);
            }
        });
    }

    /**
     * Executes a stored procedure and returns an output parameter (string).
     */
    @Override
    public CompletableFuture<String> executeOutputStoredProcedure(String spName, Map<String, Object> parameters) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = DriverManager.getConnection(CONNECTION_STRING);
                 CallableStatement stmt = buildCallableStatement(conn, spName, parameters)) {

                stmt.registerOutParameter("ReturnValue", Types.INTEGER);
                stmt.registerOutParameter("OutputParameter", Types.NVARCHAR);

                int affected = stmt.executeUpdate();
                int returnValue = stmt.getInt("ReturnValue");
                String outputValue = stmt.getString("OutputParameter");

                if (returnValue == -1) {
                    throw new RuntimeException(SQLConstants.SQL_ERROR +
                            String.valueOf(parameters.get(SQLConstants.STATEMENT_TYPE)));
                }

                if (affected < 0 && returnValue == 1) {
                    return outputValue;
                }
                return outputValue;

            } catch (SQLException ex) {
                throw handleSqlException(ex);
            }
        });
    }

    /**
     * Helper: Builds CallableStatement from parameters.
     */
    private CallableStatement buildCallableStatement(Connection conn, String spName, Map<String, Object> parameters) throws SQLException {
        StringBuilder placeholders = new StringBuilder();
        for (int i = 0; i < parameters.size(); i++) {
            placeholders.append("?,");
        }
        if (placeholders.length() > 0) {
            placeholders.deleteCharAt(placeholders.length() - 1);
        }

        CallableStatement stmt = conn.prepareCall("{call " + spName + "(" + placeholders + ")}");

        int index = 1;
        for (Map.Entry<String, Object> entry : parameters.entrySet()) {
            stmt.setObject(index++, entry.getValue());
        }
        return stmt;
    }

    /**
     * Helper: Convert SQLException into RuntimeException (like HttpRequestException in C#).
     */
    private RuntimeException handleSqlException(SQLException ex) {
        String[] error = ex.getMessage().split(";");
        if (error.length >= 2) {
            int statusCode = Integer.parseInt(error[0]);
            return new RuntimeException("SQL Error: " + error[1] + " (Code: " + statusCode + ")", ex);
        }
        return new RuntimeException("SQL Error: " + ex.getMessage(), ex);
    }
}
