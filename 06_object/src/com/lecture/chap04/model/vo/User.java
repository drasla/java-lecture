package com.lecture.chap04.model.vo;

public class User {
    private String userId;
    private String userName;
    private int age;
    private double point;

    public User(String id, String name) {
        this.userId = id;
        this.userName = name;
    }

    public User(String id, String name, int age, double point) {
        this.userId = id;
        this.userName = name;
        this.age = age;
        this.point = point;
    }

    public void inform() {
        System.out.println("userId : " + userId);
        System.out.println("userName : " + userName);
        System.out.println("age : " + age);
        System.out.println("point : " + point);
    }
}
