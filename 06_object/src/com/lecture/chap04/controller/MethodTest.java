package com.lecture.chap04.controller;

import com.lecture.chap04.model.vo.User;

public class MethodTest {
    public void method1() {
        System.out.println("매개변수와 반환 값 둘 다 없는 메소드입니다.");
    }

    public int method2(int num) {
        return num;
    }

    public void method3(int num, String str) {
        System.out.println(str);
        System.out.println(num);
    }

    public double method4(int num1, double num2) {
        return num1 - num2;
    }

    // 매개변수로 주소값 전하기(배열)
    public void method5(double[] dArr) {
        System.out.println(dArr);
    }

    public User method6() {
        User u = new User("아이디", "이름");
        System.out.println(u);
        return u;
    }
}