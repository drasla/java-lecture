package com.lecture;

public class A_Variable {
    public void declareVariable() {
        boolean isTrue;

        byte bNum;
        short sNum;
        int iNum;
        long lNum;

        char chr;
        String str;

        float fNum;
        double dNum;

        isTrue = true;
        bNum = 1;
        sNum = 1;
        iNum = 1;
        lNum = 1;
        chr = 'A';
        str = "ABC";
        fNum = 3.14f;
        dNum = 2.71828;
    }

    public void initVariable() {
        boolean isTrue = false;

        byte bNum = -8;
        short sNum = 129;
        int iNum = 0;
        long lNum = 123456789L;

        float fNum = 3.14f;
        double dNum = 987654.321;

        char ch = ' ';
        String str = "";

        System.out.println("isTrue = " + isTrue);
        System.out.println("bNum = " + bNum);
        System.out.println("sNum = " + sNum);
        System.out.println("iNum = " + iNum);
        System.out.println("lNum = " + lNum);
        System.out.println("fNum = " + fNum);
        System.out.println("dNum = " + dNum);
        System.out.println("ch = " + ch);
        System.out.println("str = " + str);
    }
}
