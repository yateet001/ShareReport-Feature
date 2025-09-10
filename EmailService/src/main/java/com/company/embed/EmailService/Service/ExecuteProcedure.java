package com.company.embed.EmailService.Service;

import com.company.embed.EmailService.Interface.IExecuteProcedure;
import com.company.embed.EmailService.Interface.ISQLConnector;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class ExecuteProcedure implements IExecuteProcedure {

    private final ISQLConnector sqlConnector;

    public ExecuteProcedure(Keyvault keyvault) {
        this.sqlConnector = new SQLConnector(keyvault);
    }

    /**
     * Executes a stored procedure for reading data and returns the results as a List of Maps.
     *
     * @param parameters Parameters to pass to the stored procedure.
     * @param spName     The name of the stored procedure.
     * @return CompletableFuture with List of Maps (each row is a Map<column, value>).
     */
    @Override
    public CompletableFuture<ResultSet> executeReadProcedure(
            Map<String, Object> parameters, String spName) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                Connection conn = sqlConnector.getConnection();
                CallableStatement stmt = buildCallableStatement(conn, spName, parameters);
                boolean hasResultSet = stmt.execute();
                if (hasResultSet) {
                    return stmt.getResultSet(); // connection must remain open!
                } else {
                    return null;
                }
            } catch (SQLException e) {
                throw new RuntimeException("Error executing read procedure: " + spName, e);
            }
        });
    }



    /**
     * Executes a stored procedure for writing data and returns affected row count.
     *
     * @param parameters Parameters to pass to the stored procedure.
     * @param spName     The name of the stored procedure.
     * @return CompletableFuture with integer (rows affected).
     */
    @Override
    public CompletableFuture<Integer> executeWriteProcedure(Map<String, Object> parameters, String spName) {
        return CompletableFuture.supplyAsync(() -> {
            try (Connection conn = sqlConnector.getConnection();
                 CallableStatement stmt = buildCallableStatement(conn, spName, parameters)) {
                return stmt.executeUpdate();
            } catch (SQLException e) {
                throw new RuntimeException("Error executing write procedure: " + spName, e);
            }
        });
    }

    /**
     * Helper to build CallableStatement with parameters.
     */
    private CallableStatement buildCallableStatement(Connection conn, String spName, Map<String, Object> parameters) throws SQLException {
        // Build SQL like {call spName(?, ?, ?)}
        StringBuilder sql = new StringBuilder("{call ").append(spName).append("(");
        sql.append("?,".repeat(Math.max(0, parameters.size())));
        if (!parameters.isEmpty()) {
            sql.setLength(sql.length() - 1); // remove last comma
        }
        sql.append(")}");

        CallableStatement stmt = conn.prepareCall(sql.toString());

        int index = 1;
        for (Object value : parameters.values()) {
            stmt.setObject(index++, value);
        }

        return stmt;
    }
}
