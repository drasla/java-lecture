package com.lecture.chap01;

public class Run {
    public static void main(String[] args) {
        Account ac = new Account();
        ac.deposit(300);
        ac.withdraw(100);
        ac.displayBalance();
    }
}
