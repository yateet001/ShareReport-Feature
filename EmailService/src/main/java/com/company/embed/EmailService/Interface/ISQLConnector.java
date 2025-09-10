package com.company.embed.EmailService.Interface;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.CompletableFuture;
import java.util.List;
import java.util.Map;

public interface ISQLConnector {

	   Connection getConnection() throws SQLException;


    /**
     * Executes a read stored procedure and returns the results as a list of rows.
     * Each row is represented as a map of column names to values.
     *
     * @param sqlCommand the SQL command or stored procedure call
     * @return a CompletableFuture containing the list of rows
     */
    CompletableFuture<List<Map<String, Object>>> executeReadStoredProcedure(String sqlCommand) throws SQLException;

    /**
     * Executes a write stored procedure and returns the number of affected rows.
     *
     * @param sqlCommand the SQL command or stored procedure call
     * @return a CompletableFuture containing the number of affected rows
     */
    CompletableFuture<Integer> executeWriteStoredProcedure(String sqlCommand) throws SQLException;
    
}
