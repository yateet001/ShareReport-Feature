package com.visa.Embed.Model;

import java.util.List;

/**
 * Class for representing the theme object.
 */
public class ThemeObject {

    private String name;
    private List<String> dataColors;
    private String background;
    private String foreground;
    private String tableAccent;
    private TextClasses textClasses;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getDataColors() {
        return dataColors;
    }

    public void setDataColors(List<String> dataColors) {
        this.dataColors = dataColors;
    }

    public String getBackground() {
        return background;
    }

    public void setBackground(String background) {
        this.background = background;
    }

    public String getForeground() {
        return foreground;
    }

    public void setForeground(String foreground) {
        this.foreground = foreground;
    }

    public String getTableAccent() {
        return tableAccent;
    }

    public void setTableAccent(String tableAccent) {
        this.tableAccent = tableAccent;
    }

    public TextClasses getTextClasses() {
        return textClasses;
    }

    public void setTextClasses(TextClasses textClasses) {
        this.textClasses = textClasses;
    }
}