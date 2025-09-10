package com.visa.Embed.Model;

import java.util.List;

public class VisualSubscriptionModel {
    private String datasetName;
    private String tenantId;
    private String datasetId;
    private Schema schema;
    private List<CustomTargetType> visibleColumns;
    private String visualName;

    // Getters and Setters
    public String getDatasetName() { return datasetName; }
    public void setDatasetName(String datasetName) { this.datasetName = datasetName; }

    public String getTenantId() { return tenantId; }
    public void setTenantId(String tenantId) { this.tenantId = tenantId; }

    public String getDatasetId() { return datasetId; }
    public void setDatasetId(String datasetId) { this.datasetId = datasetId; }

    public Schema getSchema() { return schema; }
    public void setSchema(Schema schema) { this.schema = schema; }

    public List<CustomTargetType> getVisibleColumns() { return visibleColumns; }
    public void setVisibleColumns(List<CustomTargetType> visibleColumns) { this.visibleColumns = visibleColumns; }

    public String getVisualName() { return visualName; }
    public void setVisualName(String visualName) { this.visualName = visualName; }

    // Nested Classes
    public static class Schema {
        private List<CustomTableType> tables;
        private List<CustomFilterType> filters;

        public List<CustomTableType> getTables() { return tables; }
        public void setTables(List<CustomTableType> tables) { this.tables = tables; }

        public List<CustomFilterType> getFilters() { return filters; }
        public void setFilters(List<CustomFilterType> filters) { this.filters = filters; }
    }

    public static class CustomTableType {
        private String tableName;
        private List<String> columns;
        private List<String> measures;

        public String getTableName() { return tableName; }
        public void setTableName(String tableName) { this.tableName = tableName; }

        public List<String> getColumns() { return columns; }
        public void setColumns(List<String> columns) { this.columns = columns; }

        public List<String> getMeasures() { return measures; }
        public void setMeasures(List<String> measures) { this.measures = measures; }
    }

    public static class CustomFilterType {
        private CustomTargetType target;
        private List<String> values;
        private Integer filterType;
        private CustomOrderByType orderBy;
        private String operator;
        private String logicalOperator;
        private List<CustomConditionType> conditions;
        private Integer itemCount;
        private Boolean includeToday;
        private Integer operatorRelative;
        private Integer timeUnitType;
        private Integer timeUnitCount;

        public CustomTargetType getTarget() { return target; }
        public void setTarget(CustomTargetType target) { this.target = target; }

        public List<String> getValues() { return values; }
        public void setValues(List<String> values) { this.values = values; }

        public Integer getFilterType() { return filterType; }
        public void setFilterType(Integer filterType) { this.filterType = filterType; }

        public CustomOrderByType getOrderBy() { return orderBy; }
        public void setOrderBy(CustomOrderByType orderBy) { this.orderBy = orderBy; }

        public String getOperator() { return operator; }
        public void setOperator(String operator) { this.operator = operator; }

        public String getLogicalOperator() { return logicalOperator; }
        public void setLogicalOperator(String logicalOperator) { this.logicalOperator = logicalOperator; }

        public List<CustomConditionType> getConditions() { return conditions; }
        public void setConditions(List<CustomConditionType> conditions) { this.conditions = conditions; }

        public Integer getItemCount() { return itemCount; }
        public void setItemCount(Integer itemCount) { this.itemCount = itemCount; }

        public Boolean getIncludeToday() { return includeToday; }
        public void setIncludeToday(Boolean includeToday) { this.includeToday = includeToday; }

        public Integer getOperatorRelative() { return operatorRelative; }
        public void setOperatorRelative(Integer operatorRelative) { this.operatorRelative = operatorRelative; }

        public Integer getTimeUnitType() { return timeUnitType; }
        public void setTimeUnitType(Integer timeUnitType) { this.timeUnitType = timeUnitType; }

        public Integer getTimeUnitCount() { return timeUnitCount; }
        public void setTimeUnitCount(Integer timeUnitCount) { this.timeUnitCount = timeUnitCount; }
    }

    public static class CustomTargetType {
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

    public static class CustomOrderByType {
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

    public static class CustomConditionType {
        private String operator;
        private Object value;

        public String getOperator() { return operator; }
        public void setOperator(String operator) { this.operator = operator; }

        public Object getValue() { return value; }
        public void setValue(Object value) { this.value = value; }
    }
}
