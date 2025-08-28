package com.practice.leap2.controller;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LeapController {
    public boolean isLeapYear(int year) {
        return LocalDate.of(year, 1, 1).isLeapYear();
    }

    public long leapDate(LocalDate date) {
        LocalDate start = LocalDate.of(1, 1, 1);
        return ChronoUnit.DAYS.between(start, date) + 1;
    }
}
