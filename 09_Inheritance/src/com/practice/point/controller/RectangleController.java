package com.practice.point.controller;

import com.practice.point.model.vo.Rectangle;

public class RectangleController {
    private Rectangle r = new Rectangle();

    public String calcPerimeter(int x, int y, int width, int height) {
        r.setHeight(height);
        r.setWidth(width);
        r.setX(x);
        r.setY(y);
        return r + " / " + 2 * (width + height);
    }

    public String calcArea(int x, int y, int width, int height) {
        r.setHeight(height);
        r.setWidth(width);
        r.setX(x);
        r.setY(y);
        return r + " / " + width * height;
    }
}
