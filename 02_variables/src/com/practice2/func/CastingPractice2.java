package com.practice2.func;

import java.util.Scanner;

public class CastingPractice2 {
    public void method() {
        Scanner sc = new Scanner(System.in);

        System.out.print("국어 : ");
        double korean = Double.parseDouble(sc.nextLine());
        System.out.print("영어 : ");
        double english = Double.parseDouble(sc.nextLine());
        System.out.print("수학 : ");
        double math = Double.parseDouble(sc.nextLine());

        System.out.printf("총점 : %d\n", (int) (korean + english + math));
        System.out.printf("평균 : %d\n", (int) (korean + english + math) / 3);
    }
}
