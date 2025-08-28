package com.lecture.chap04.run;

import com.lecture.chap04.model.vo.User;

public class Run {
    public static void main(String[] args) {
        User u1 = new User("drasla", "윤해봉"); // User 메소드에 인자 없음
        u1.inform(); // userId, userName, age, point
    }
}
