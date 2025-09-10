package com.company.embed.EmailService.Service;

import com.company.embed.EmailService.Interface.ISQLConnector;

import java.sql.*;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class SQLConnector implements ISQLConnector {
	
	private String url;
    private String username;
    private String password;

    public SQLConnector(String url, String username, String password) {
        this.keyvault = null;
		this.url = url;
        this.username = username;
        this.password = password;
    }

    @Override
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }

    private final Keyvault keyvault;

    public SQLConnector(Keyvault keyvault) {
        this.keyvault = keyvault;
    }

    /**
     * Executes a stored procedure in the database and returns the results as a List of Maps.
     *
     * @param sqlCommand SQL command text (stored procedure call).
     * @param parameters Parameters for the stored procedure.
     * @return CompletableFuture with result set as a List of Maps.
     */
    @Override
    public CompletableFuture<List<Map<String, Object>>> executeReadStoredProcedure(String sqlCommands) {
    	return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = DriverManager.getConnection(keyvault.getConnectionString());
                 CallableStatement stmt = conn.prepareCall("{call " + sqlCommands + "}")) {

                List<Map<String, Object>> results = new ArrayList<>();
                try (ResultSet rs = stmt.executeQuery()) {
                    int columnCount = rs.getMetaData().getColumnCount();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        for (int i = 1; i <= columnCount; i++) {
                            row.put(rs.getMetaData().getColumnLabel(i), rs.getObject(i));
                        }
                        results.add(row);
                    }
                }
                return results;

            } catch (SQLException e) {
                throw new RuntimeException("SQL Read Procedure failed: " + e.getMessage(), e);
            }
        });
    }

    /**
     * Executes a stored procedure in the database and returns the number of affected rows.
     *
     * @param sqlCommand SQL command text (stored procedure call).
     * @param parameters Parameters for the stored procedure.
     * @return CompletableFuture with affected row count.
     */
    @Override
    public CompletableFuture<Integer> executeWriteStoredProcedure(String sqlCommand) {
    	return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = DriverManager.getConnection(keyvault.getConnectionString());
                 CallableStatement stmt = conn.prepareCall("{call " + sqlCommand + "}")) {

                return stmt.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException("SQL Write Procedure failed: " + e.getMessage(), e);
            }
        });
    }

    /**
     * Helper: Build CallableStatement for stored procedure execution.
     */
//    private CallableStatement buildCallableStatement(Connection conn, String spName, Map<String, Object> parameters) throws SQLException {
//        // Build SQL like {call spName(?, ?, ?)}
//        StringBuilder sql = new StringBuilder("{call ").append(spName).append("(");
//        sql.append("?,".repeat(Math.max(0, parameters.size())));
//        if (!parameters.isEmpty()) {
//            sql.setLength(sql.length() - 1); // remove trailing comma
//        }
//        sql.append(")}");
//
//        CallableStatement stmt = conn.prepareCall(sql.toString());
//
//        int index = 1;
//        for (Object value : parameters.values()) {
//            stmt.setObject(index++, value);
//        }
//
//        return stmt;
//    }
}
