package com.lecture;

import java.util.Objects;
import java.util.Scanner;

public class D_While {
    public void method1() {
        int i = 1;
        while (i <= 5) {
            System.out.println(i);
            i++;
        }
    }

    public void method2() {
        // 5부터 1까지 출력
        int i = 5;
        while (i >= 1) {
            System.out.println(i);
            i--;
        }
    }

    public void method3() {
        // 1에서 10사이의 홀수만 출력
        int i = 10;
        while (i >= 1) {
            if (i % 2 == 1) {
                System.out.println(i);
            }
            i--;
        }
    }

    public void method4() {
        // 정수 두 개를 입력 받아 그 사이 숫자 출력
        Scanner sc = new Scanner(System.in);

        System.out.print("첫 번째 : ");
        int num1 = sc.nextInt();
        sc.nextLine();

        System.out.print("두 번째 : ");
        int num2 = sc.nextInt();
        sc.nextLine();

        while (num1 <= num2) {
            System.out.println(num1);
            num1++;
        }
    }

    public void method5() {
        // 2단부터 9단까지 출력

        int num = 2;
        while (num <= 9) {
            System.out.println(num + " * 1 = " + (num * 1));
            System.out.println(num + " * 2 = " + (num * 2));
            System.out.println(num + " * 3 = " + (num * 3));
            System.out.println(num + " * 4 = " + (num * 4));
            System.out.println(num + " * 5 = " + (num * 5));
            System.out.println(num + " * 6 = " + (num * 6));
            System.out.println(num + " * 7 = " + (num * 7));
            System.out.println(num + " * 8 = " + (num * 8));
            System.out.println(num + " * 9 = " + (num * 9));
            num++;
        }
    }

    public void method6() {
        // 아날로그 시계 0시 0분 부터 23시 59분까지
        int num1 = 0;
        int num2 = 0;

        while (num1 < 24) {
            while (num2 < 60) {
                System.out.println(num1 + "시 " + num2 + "분");
                num2++;
            }
            num1++;
            num2 = 0;
        }
    }

    public void method8() {
        Scanner sc = new Scanner(System.in);

        int menu = 0;
        do {
            System.out.println("1. 1~5 출력");
            System.out.println("2. 5~1 출력");
            System.out.println("3. 1~10 사이의 홀수 출력");
            System.out.println("9. 종료");
            System.out.print("메뉴 선택 : ");

            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    method1();
                    break;
                case 2:
                    method2();
                    break;
                case 3:
                    method3();
                    break;
                case 9:
                    System.out.println("프로그램을 종료합니다.");
                    System.exit(0);
                default:
                    System.out.println("잘못된 값이 입력되었습니다.");
            }
        } while (true);

    }

    public void method7() {
        Scanner sc = new Scanner(System.in);

        String str = "";
        do {
            System.out.print("문자열 : ");
            str = sc.nextLine();
            System.out.println(str);
        } while (!Objects.equals(str, "exit"));
//        while (true) {
//            System.out.print("문자열 : ");
//            String str = sc.nextLine();
//            if (str.equals("exit")) {
//                break;
//            }
//            System.out.println(str);
//        }
    }

    public void method9() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1. 1~5 출력");
            System.out.println("2. 5~1 출력");
            System.out.println("3. 1~10 사이의 홀수 출력");
            System.out.println("9. 종료");
            System.out.print("메뉴 선택 : ");
            int menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    method1();
                    break;
                case 2:
                    method2();
                    break;
                case 3:
                    method3();
                    break;
                case 9:
                    System.out.println("프로그램을 종료합니다.");
                    System.exit(0);
                default:
                    System.out.println("잘못된 값이 입력되었습니다.");
            }
        }
    }
}
