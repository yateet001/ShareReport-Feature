package com.visa.Embed.Interface;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Interface for SQL connector.
 */
public interface ISQLConnector {

    /**
     * Executes a stored procedure in the database and returns results as a table-like object.
     *
     * @param spName     Stored procedure name
     * @param parameters Map of input parameters
     * @return CompletableFuture with query results as List of Maps
     */
    CompletableFuture<List<Map<String, Object>>> executeReadStoredProcedure(String spName, Map<String, Object> parameters) throws SQLException;

    /**
     * Executes a stored procedure in the database and returns affected rows.
     *
     * @param spName     Stored procedure name
     * @param parameters Map of input parameters
     * @return CompletableFuture with affected row count
     */
    CompletableFuture<Integer> executeWriteStoredProcedure(String spName, Map<String, Object> parameters) throws SQLException;

    /**
     * Executes a stored procedure with output parameter and returns its string value.
     *
     * @param spName     Stored procedure name
     * @param parameters Map of input parameters (may include OUT param marker)
     * @return CompletableFuture with output string
     */
    CompletableFuture<String> executeOutputStoredProcedure(String spName, Map<String, Object> parameters) throws SQLException;
}
