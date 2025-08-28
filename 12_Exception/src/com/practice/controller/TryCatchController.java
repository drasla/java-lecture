package com.practice.controller;

import java.io.IOException;

public class TryCatchController {
    public void method1() {
        System.out.println("method1() 호출됨...");
        try {
            method2();
        } catch (IOException e) {
            e.printStackTrace();
        }
        System.out.println("method1() 종료됨...");
    }

    public void method2() throws IOException {
        System.out.println("method2() 호출됨...");
        throw new IOException();
    }
}
