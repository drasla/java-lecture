package com.lecture.chap01.model.vo;

public class Child1 {
    private String str;

    public Child1() {
        Parent p = new Parent();
        //p.num = 10; -> 불가. private 변수
        p.dNum = 10.0; // default. 같은 패키지 내에서 접근 가능
        p.bool = false; // protected. 같은 패키지 또는 상속일 때 접근 가능
        p.ch = 'a'; // public. 아무렇게나 접근 가능
    }

    public void setStr(String str) {
        this.str = str;
    }

    public String getStr() {
        return str;
    }
}
