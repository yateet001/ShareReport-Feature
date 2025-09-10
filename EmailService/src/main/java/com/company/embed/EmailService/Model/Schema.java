package com.company.embed.EmailService.Model;

import java.util.List;

public class Schema {
	private List<CustomTableType> tables;
    private List<CustomFilterType> filters;

    public List<CustomTableType> getTables() { return tables; }
    public void setTables(List<CustomTableType> tables) { this.tables = tables; }

    public List<CustomFilterType> getFilters() { return filters; }
    public void setFilters(List<CustomFilterType> filters) { this.filters = filters; }
}
