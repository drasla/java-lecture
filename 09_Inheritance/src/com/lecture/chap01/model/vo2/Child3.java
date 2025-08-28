package com.lecture.chap01.model.vo2;

import com.lecture.chap01.model.vo.Parent;

public class Child3 {
    public Child3() {
        Parent p = new Parent();
//        p.num = 10;  -> private. 불가
//        p.dNum = 10.0; -> default. 다른 패키지라 접근 불가
//        p.bool = false; -> protected. 다른 패키지라 접근 불가
        p.ch = 'a';
    }
}