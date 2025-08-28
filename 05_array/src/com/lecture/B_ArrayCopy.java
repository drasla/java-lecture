package com.lecture;

import java.util.Arrays;

public class B_ArrayCopy {
    public void method1() {
        int[] original = {1, 2, 3, 4, 5};
        int[] copyArr = original;

        System.out.println("original : " + original);
        for (int i = 0; i < original.length; i++) {
            System.out.print(original[i] + " ");
        }
        System.out.println();

        System.out.println("copyArr : " + copyArr);
        for (int i = 0; i < copyArr.length; i++) {
            System.out.print(copyArr[i] + " ");
        }
        System.out.println();

        System.out.println("=== copyArr[0] = 99; ===");
        System.out.println();
    }

    public void method2() {
        int[] originalArr = {1, 2, 3, 4, 5};
        int[] copyArr = new int[5];

        System.out.println("original : " + originalArr);
        for (int i = 0; i < originalArr.length; i++) {
            System.out.print(originalArr[i] + " ");
        }
        System.out.println();

        System.out.println("copyArr : " + copyArr);
        for (int i = 0; i < copyArr.length; i++) {
            System.out.print(copyArr[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < originalArr.length; i++) {
            copyArr[i] = originalArr[i];
        }

        originalArr[0] = 99;


    }

    public void method3() {
        int[] originalArr = {1, 2, 3, 4, 5};
        int[] copyArr = new int[5];

        System.arraycopy(originalArr, 0, copyArr, 0, originalArr.length);
    }

    public void method4() {
        int[] originalArr = {1, 2, 3, 4, 5};
        int[] copyArr = new int[5];

        String str = "";

        for (int i = 0; i < copyArr.length; i++) {
            if (i != copyArr.length - 1) {
                str += originalArr[i] + ", ";
            } else {
                str += originalArr[i];
            }
        }
        System.out.println("처음 copyArr : " + str);
        copyArr = Arrays.copyOf(originalArr, originalArr.length);
    }
}
