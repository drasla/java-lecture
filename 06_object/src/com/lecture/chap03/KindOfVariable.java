package com.lecture.chap03;

public class KindOfVariable {
    private int globalNum;
    private static int staticNum;
    public static int testNum;

    public void test() {
        globalNum++;
        System.out.println("globalNum : " + globalNum);
        staticNum++;
        System.out.println("staticNum : " + staticNum);
    }

    public void method1(int num) {
        System.out.println(globalNum);

        int localNum = 0;
        System.out.println(localNum);

        System.out.println(num);
    }
}
