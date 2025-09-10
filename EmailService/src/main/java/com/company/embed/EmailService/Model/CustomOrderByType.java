package com.company.embed.EmailService.Model;

public class CustomOrderByType {
    private String tableName;
    private String column;
    private String measure;
    private String aggregationFunction;

    public String getTableName() { return tableName; }
    public void setTableName(String tableName) { this.tableName = tableName; }

    public String getColumn() { return column; }
    public void setColumn(String column) { this.column = column; }

    public String getMeasure() { return measure; }
    public void setMeasure(String measure) { this.measure = measure; }

    public String getAggregationFunction() { return aggregationFunction; }
    public void setAggregationFunction(String aggregationFunction) { this.aggregationFunction = aggregationFunction; }
}