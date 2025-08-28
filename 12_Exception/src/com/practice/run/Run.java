package com.practice.run;

import com.practice.controller.TryCatchController;

import java.io.IOException;

public class Run {
    public static void main(String[] args) throws IOException {
        TryCatchController tcc = new TryCatchController();

        tcc.method1();
        tcc.method2();
    }
}
