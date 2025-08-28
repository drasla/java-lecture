package com.lecture.chap02.model.vo;

public class Snake extends Animal {
    private String pattern;

    public Snake() {
    }

    public Snake(String name, int age, double weight, String pattern) {
        super(name, age, weight);
        this.pattern = pattern;
    }

    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    @Override
    public String toString() {
        return String.format("{\"name\":\"%s\", \"age\":%d, \"weight\":%f, \"pattern\":\"%s\"}", super.getName(), super.getAge(), super.getWeight(), pattern);
    }
}
