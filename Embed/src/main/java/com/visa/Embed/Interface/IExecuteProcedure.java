package com.visa.Embed.Interface;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

public interface IExecuteProcedure {

    /**
     * Executes a stored procedure in the database and returns the results as a list of maps.
     * Each map represents a row, with column names as keys.
     *
     * @param parameters Dictionary of parameters for the stored procedure
     * @param spName Name of the stored procedure
     * @return CompletableFuture with list of rows
     */
	CompletableFuture<List<Map<String, Object>>> executeReadProcedure(Map<String, Object> parameters, String spName);

    /**
     * Executes a stored procedure in the database and returns an integer (like rows affected).
     *
     * @param parameters Dictionary of parameters for the stored procedure
     * @param spName Name of the stored procedure
     * @return CompletableFuture with integer result
     */
	CompletableFuture<Integer> executeWriteProcedure(Map<String, Object> parameters, String spName);

    /**
     * Executes a stored procedure in the database and returns an output string.
     *
     * @param parameters Dictionary of parameters for the stored procedure
     * @param spName Name of the stored procedure
     * @return CompletableFuture with string output
     */
	CompletableFuture<String> executeOutputWriteProcedure(Map<String, Object> parameters, String spName);
}
