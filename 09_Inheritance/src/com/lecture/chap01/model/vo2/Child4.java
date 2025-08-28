package com.lecture.chap01.model.vo2;

import com.lecture.chap01.model.vo.Parent;

public class Child4 extends Parent {
    private String str;

    public Child4() {
//        super.num = 40; -> private라 불가
//         super.dNum = 12.3; -> default. 다른 패키지라 불가
        super.bool = false; // protected. 상속이라 가능
        super.ch = 'e'; // public.
    }
}

