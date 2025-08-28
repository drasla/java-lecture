package com.lecture;

public class D_Cast {
    public void cast1() {
        byte bNum = 3;
        int iNum = bNum;

        long lNum = 100L;
        float fNum = lNum;

        int num = 'P';
        System.out.println(num);

        char ch1 = 65;
        System.out.println(ch1);

        int num2 = -10;
        char ch2 = (char)num2;
        System.out.println(ch2);
    }

    public void cast2() {
        int iNum = 10;
        long lNum = iNum;

        long result1 = iNum + lNum;
        int result2 = iNum + (int)lNum;
        System.out.println(result1 + result2);
    }

}