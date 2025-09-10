package com.company.embed.EmailService.Interface;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.sql.ResultSet;

public interface IExecuteProcedure {

    /**
     * Executes a read (SELECT) stored procedure and returns the result set.
     *
     * @param parameters Map of parameter names and values
     * @param spName Name of the stored procedure
     * @return CompletableFuture containing a ResultSet with the results
     */
    CompletableFuture<ResultSet> executeReadProcedure(Map<String, Object> parameters, String spName);

    /**
     * Executes a write (INSERT/UPDATE/DELETE) stored procedure and returns the number of affected rows.
     *
     * @param parameters Map of parameter names and values
     * @param spName Name of the stored procedure
     * @return CompletableFuture containing the number of affected rows
     */
    CompletableFuture<Integer> executeWriteProcedure(Map<String, Object> parameters, String spName);
}
