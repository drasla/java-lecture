package com.practice.leap2.view;

import com.practice.leap2.controller.LeapController;

import java.time.LocalDate;

public class LeapView {
    public LeapView() {
        LocalDate today = LocalDate.now();
        int year = today.getYear();

        LeapController lc = new LeapController();
        boolean leap = lc.isLeapYear(year);

        if (leap) {
            System.out.println(year + "년은 윤년입니다.");
        } else {
            System.out.println(year + "년은 평년입니다.");
        }

        System.out.println("총 날짜 수 : " + lc.leapDate(today));
    }
}