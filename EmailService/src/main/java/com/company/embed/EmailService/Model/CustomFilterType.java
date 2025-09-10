package com.company.embed.EmailService.Model;

import java.util.List;

public class CustomFilterType {
	public CustomTargetType target;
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

    // Getters and Setters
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