package com.lecture.chap01.model.vo;

public class Child2 extends Parent {
    private String str;

    public Child2() {
//        super.num = 40; -> 불가. private
        super.dNum = 12.3; // default. 같은 패키지
        super.bool = true; // protected. 같은 패키지
        super.ch = 'b'; // public.
    }

    public void setStr(String str) {
        this.str = str;
    }

    public String getStr() {
        return str;
    }
}
