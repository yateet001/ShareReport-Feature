package com.visa.Embed.Common;

import com.visa.Embed.Interface.IExecuteProcedure;
import com.visa.Embed.Interface.ISQLConnector;

import org.springframework.stereotype.Component;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Class for executing stored procedures.
 */
@Component
public class ExecuteProcedure implements IExecuteProcedure {

    private final ISQLConnector sqlConnector;

    /**
     * Constructor for ExecuteProcedure.
     *
     * @param sqlConnector SQL connector interface
     */
    public ExecuteProcedure(ISQLConnector sqlConnector) {
        this.sqlConnector = sqlConnector;
    }

    /**
     * Executes a stored procedure and returns results as a table-like object (List<Map<String,Object>>).
     *
     * @param parameters Map of parameters
     * @param spName     Stored procedure name
     * @return CompletableFuture with query result
     */
    @Override
    public CompletableFuture<List<Map<String, Object>>> executeReadProcedure(
            Map<String, Object> parameters, String spName) {
            try {
                return sqlConnector.executeReadStoredProcedure(spName, parameters);
            } catch (SQLException e) {
                throw new RuntimeException("Error executing read stored procedure: " + spName, e);
            }
    }

    /**
     * Executes a stored procedure for writing and returns affected row count.
     *
     * @param parameters Map of parameters
     * @param spName     Stored procedure name
     * @return CompletableFuture with affected rows
     */
    @Override
    public CompletableFuture<Integer> executeWriteProcedure(Map<String, Object> parameters, String spName) {
        try {
            return sqlConnector.executeWriteStoredProcedure(spName, parameters);
        } catch (SQLException e) {
            CompletableFuture<Integer> failed = new CompletableFuture<>();
            failed.completeExceptionally(new RuntimeException("Error executing write stored procedure: " + spName, e));
            return failed;
        }
    }


    /**
     * Executes a stored procedure with output parameter and returns a string.
     *
     * @param parameters Map of parameters
     * @param spName     Stored procedure name
     * @return CompletableFuture with output value
     */
    @Override
    public CompletableFuture<String> executeOutputWriteProcedure(Map<String, Object> parameters, String spName) {
          try {
              return sqlConnector.executeOutputStoredProcedure(spName, parameters);
          } catch (SQLException e) {
              throw new RuntimeException("Error executing output stored procedure: " + spName, e);
         }
    }
}
