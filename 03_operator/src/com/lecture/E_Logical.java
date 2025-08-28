package com.lecture;

import java.util.Scanner;

public class E_Logical {
    public void method1() {
        Scanner sc = new Scanner(System.in);

        System.out.print("정수 하나 입력 : ");
        sc.nextInt();
        sc.nextLine();

//        System.out.println("1부터 100 사이의 숫자인지 확인 : " + (sc.hasNextInt() && sc.nextInt() >= 1 && sc.nextInt() <= 100))
    }

    public void method2() {
        Scanner sc = new Scanner(System.in);

        System.out.print("1글자를 입력해주세요 : ");
        String input = sc.nextLine();
        int a = 65;
        int b = 90;
        System.out.print("영어 대문자가 맞습니까? : " + (input.charAt(0) >= (char) a && input.charAt(0) <= (char) b) + "\n");

        char ch2;
        do {
            System.out.print("계속 하시려면 Y 또는 y를 입력하세요 : ");
            ch2 = sc.nextLine().charAt(0);
        } while (ch2 == 'Y' || ch2 == 'y');
    }


}
