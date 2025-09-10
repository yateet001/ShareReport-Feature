package com.visa.Embed.Model;

/**
 * Class for representing a singular TextClass in a theme object.
 */
class TextClass {

    private String color;
    private String fontFace;
    private int fontSize;

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getFontFace() {
        return fontFace;
    }

    public void setFontFace(String fontFace) {
        this.fontFace = fontFace;
    }

    public int getFontSize() {
        return fontSize;
    }

    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }
}
