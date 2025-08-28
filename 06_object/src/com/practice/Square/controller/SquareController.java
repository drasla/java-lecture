package com.practice.Square.controller;

import com.practice.Square.model.vo.Square;

public class SquareController {
    Square square = new Square();

    public Square createSquare(double height, double width) {
        square.setHeight(height);
        square.setWidth(width);
        return square;
    }

    public double calcPerimeter() {
        return 2 * (square.getHeight() + square.getWidth());
    }

    public double calcArea() {
        return square.getHeight() * square.getWidth();
    }

    public boolean paintColor(String color) {
        square.setColor(color);
        return true;
    }

    public String print() {
        return square.inform();
    }
}
