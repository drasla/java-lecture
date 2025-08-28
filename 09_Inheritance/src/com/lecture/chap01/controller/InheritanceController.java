package com.lecture.chap01.controller;

import com.lecture.chap01.model.vo.Child1;
import com.lecture.chap01.model.vo.Child2;
import com.lecture.chap01.model.vo.Parent;

public class InheritanceController {
    public void method() {
        System.out.println("Parent 클래스의 num 필드 접근");
        Parent p = new Parent();
        p.setNum(9);
        System.out.println("Parent 클래스 안에 있는 num : " + p.getNum());

        System.out.println("Child1 클래스의 str 필드 접근");
        Child1 c1 = new Child1();
        c1.setStr("Hello");
        System.out.println("Child1 클래스의 str : " + c1.getStr());

        System.out.println("Child2 안에 있는 str 필드 접근");
        Child2 c2 = new Child2();
        c2.setStr("World");
        System.out.println("Child2 클래스의 str : " + c2.getStr());

        System.out.println("Child2 클래스가 상속받은 num 필드 접근");
        c2.setNum(10);
        System.out.println("Child2 클래스의 num : " + c2.getNum());
    }
}
