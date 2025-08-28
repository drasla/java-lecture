package com.lecture.chap02.model.vo;

public class Dog extends Animal {
    private double height;
    private String hair;

    public Dog() {
        super();
    }

    public Dog(String name, int age, double weight, double height, String hair) {
        super(name, age, weight);
        this.height = height;
        this.hair = hair;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public String getHair() {
        return hair;
    }

    public void setHair(String hair) {
        this.hair = hair;
    }

    @Override
    public String toString() {
        return String.format("{\"name\":\"%s\", \"age\":%d, \"weight\":%f, \"height\":%f, \"hair\":\"%s\"}", super.getName(), super.getAge(), super.getWeight(), height, hair);
    }
}
