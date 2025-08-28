package com.practice.Square.model.vo;

public class Square {
    private double height;
    private double width;
    private String color = "white";

    public Square() {
    }

    public Square(double height, double width) {
        this.height = height;
        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String inform() {
        return String.format("{\"height\": %.1f, \"width\": %.1f, \"color\": \"%s\"}", height, width, color);
    }
}
