package com.company.embed.EmailService.Model;

import java.util.List;

public class CustomTableType {
	public String tableName;
    public List<String> columns;
    public List<String> measures;

    public String getTableName() { return tableName; }
    public void setTableName(String tableName) { this.tableName = tableName; }

    public List<String> getColumns() { return columns; }
    public void setColumns(List<String> columns) { this.columns = columns; }

    public List<String> getMeasures() { return measures; }
    public void setMeasures(List<String> measures) { this.measures = measures; }
}