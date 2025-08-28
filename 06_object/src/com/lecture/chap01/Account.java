package com.lecture.chap01;

public class Account {
    private String name = "홍길동";
    private String phone = "010-1234-5678";
    private String pwd = "p0201";
    private int bankCode = 3030;
    private int balance = 0;

    public void deposit(int money) {
        if (money > 0) {
            balance += money;
            System.out.println(name + "님의 계좌에 " + money + "원이 입금되었습니다.");
        } else {
            System.out.println("잘못된 금액이 입력되었습니다.");
        }
    }

    public void withdraw(int money) {
        if (money > 0 && balance >= money) {
            balance -= money;
            System.out.println(name + "님의 계좌에서 " + money + "원이 출금되었습니다.");
        } else if (balance < money) {
            System.out.println("잔고보다 출금액이 더 큽니다.");
        } else {
            System.out.println("잘못된 금액이 입력되었습니다.");
        }
    }

    public void displayBalance() {
        System.out.println(name + "님의 잔고액은 " + balance + "원 입니다.");
    }
}
