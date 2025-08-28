package com.lecture;

public class D_Comparison {
    public void method() {
        int a = 10;
        int b = 25;

        boolean result1 = a == b;
        boolean result2 = a <= b;
        boolean result3 = a > b;
        boolean result4 = result1 != result3;
        System.out.println("result1 : " + result1);
        System.out.println("result2 : " + result2);
        System.out.println("result3 : " + result3);
        System.out.println("result4 : " + result4);

        boolean r1 = (b % 2) != 1;
        System.out.println("b가 짝수인가? : " + r1);
        System.out.println("b가 홀수인가? : " + !r1);


    }
}
