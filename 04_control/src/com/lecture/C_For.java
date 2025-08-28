package com.lecture;

import java.util.Scanner;

public class C_For {
    public void method1() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }

    public void method1_1() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("내 이름은 박신우야.");
        }
    }

    public void method2() {
        for (int i = 5; i >= 1; i--) {
            System.out.println(i);
        }
    }

    public void method2_1() {
        for (int i = 8; i > 2; i--) {
            System.out.println(i);
        }
    }

    public void method3() {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }

    public void method4() {
        Scanner sc = new Scanner(System.in);
        System.out.println("정수 두 개를 입력하세요. ");
        System.out.println("단, 첫 번째 숫자를 두 번째 숫자보다 작게 입력해주세요.");
        System.out.print("첫 번째 숫자 : ");
        int start = sc.nextInt();
        sc.nextLine();
        System.out.print("두 번째 숫자 : ");
        int end = sc.nextInt();
        sc.nextLine();

        for (int i = start; i <= end; i++) {
            System.out.println(i);
        }
    }

    public void method4_1() {
        Scanner sc = new Scanner(System.in);
        System.out.println("정수 두 개를 입력하세요. ");
        System.out.print("첫 번째 숫자 : ");
        int start = sc.nextInt();
        sc.nextLine();
        System.out.print("두 번째 숫자 : ");
        int end = sc.nextInt();
        sc.nextLine();

        int max = 0;
        int min = 0;

        if (start < end) {
            max = end;
            min = start;
        } else {
            max = start;
            min = end;
        }

        for (int i = min; i <= max; i++) {
            System.out.println(i);
        }
    }

    public void method4_2() {
        // 정수 하나를 입력 받아 그 수가 1~9 사이의 수 일 때만 그 수의 구구단을 출력
        // 조건이 맞지 않으면 '1~9 사이의 양수를 입력해야 합니다" 출력

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("숫자를 하나 입력하세요. : ");
            int num = sc.nextInt();
            sc.nextLine();

            if (num >= 1 && num <= 9) {
                System.out.println(num + "단을 출력합니다. ");
                System.out.println(num + " * 1 = " + (num * 1));
                System.out.println(num + " * 2 = " + (num * 2));
                System.out.println(num + " * 3 = " + (num * 3));
                System.out.println(num + " * 4 = " + (num * 4));
                System.out.println(num + " * 5 = " + (num * 5));
                System.out.println(num + " * 6 = " + (num * 6));
                System.out.println(num + " * 7 = " + (num * 7));
                System.out.println(num + " * 8 = " + (num * 8));
                System.out.println(num + " * 9 = " + (num * 9));
                System.out.println("---------------------------------------");
            } else {
                System.out.println("1~9 사이의 양수를 입력해야 합니다.");
            }
        }
    }

    public void method5() {
        // 1부터 10 사이의 임의의 난수를 정해 1부터 난수까지의 정수 합계 출력
        int random = (int) (Math.random() * 10);
        int sum = 0;
        for (int i = 1; i <= random; i++) {
            sum += i;
        }
        System.out.println("지정된 난수 : " + random + " | 총합 : " + sum);
    }

    public void method5_1() {
        int random = (int) (Math.random() * 50);
        System.out.print("지정된 난수 : " + random + " | ");
        if (random % 2 == 0) {
            System.out.print("짝수");
        } else {
            System.out.print("홀수");
        }
    }

    public void method6() {
        for (int i = 2; i < 10; i++) {
            System.out.println("====== " + i + "단 ======");
            for (int j = 1; j <= 9; j++) {
                System.out.println(i + " * " + j + " = " + (i * j) + " ");
            }
        }
    }

    public void method7() {
        for (int i = 0; i < 24; i++) {
            for (int j = 0; j < 60; j++) {
                System.out.println(i + "시 " + j + "분");
            }
        }
    }

    public void method8() {
        Scanner sc = new Scanner(System.in);

        System.out.print("출력할 줄 수를 입력하세요 : ");
        int num = sc.nextInt();
        sc.nextLine();
        for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public void method9() {
        // 한 줄에 별표 문자를 입력된 줄 수 와 칸 수만큼 출력
        // 단, 줄 수와 칸 수가 일치하는 위치에는 줄번호에 대한 정수 출력
        Scanner sc = new Scanner(System.in);

        System.out.print("줄 수 입력 : ");
        int line = sc.nextInt();
        sc.nextLine();

        System.out.print("칸 수 입력 : ");
        int column = sc.nextInt();
        sc.nextLine();

        for (int i = 1; i <= line; i++) {
            for (int j = 1; j <= column; j++) {
                if (i == j) {
                    System.out.print(i);
                } else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
}
