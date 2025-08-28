package com.lecture;

public class A_Array {
    public void method1() {

        int sum = 0;
        int[] arr = new int[9];

        for (int i = 0; i < 9; i++) {
            arr[i] = 10 * (i + 1);
        }

        for (int i = 0; i < 9; i++) {
            sum += arr[i];
        }
        System.out.println(sum);
    }

    public void method2() {
        double[] dArr = new double[3];
        System.out.println("dArr : " + dArr);
        for (int i = 0; i < dArr.length; i++) {
            System.out.println(dArr[i]);
        }
        System.out.println();

        dArr = new double[19];
        System.out.println("dArr : " + dArr);
        for (int i = 0; i < dArr.length; i++) {
            System.out.println(dArr[i]);
        }
    }
}
