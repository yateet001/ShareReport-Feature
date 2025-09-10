package com.company.embed.EmailService.Model;

public class CustomConditionType {
    private String operator;
    private Object value;

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public Object getValue() { return value; }
    public void setValue(Object value) { this.value = value; }
}