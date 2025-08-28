package com.lecture;

import java.util.Scanner;

public class B_Switch {
    public void method1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 값 : ");
        int num1 = sc.nextInt();
        sc.nextLine();

        System.out.print("두 번째 값 : ");
        int num2 = sc.nextInt();
        sc.nextLine();

        System.out.print("연산자(+,-,*,/) : ");
        char op = sc.next().charAt(0);

        int result = 0;
//        if (op == '+') {
//            result = num1 + num2;
//        } else if (op == '-') {
//            result = num1 - num2;
//        } else if (op == '*') {
//            result = num1 * num2;
//        } else if (op == '/') {
//            result = num1 / num2;
//        }

        switch (op) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("나누는 수에 0은 들어갈 수 없습니다.");
                } else {
                    result = num1 / num2;
                }
                break;
            default:
                System.out.println("지정한 연산자 외의 값이 입력되었습니다.");
                break;
        }

        System.out.println(result);
    }

    public void method2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("***** KH 과일가게 *****");
        System.out.println("사과, 바나나, 복숭아, 키위가 있습니다.");
        System.out.println("가격이 궁금한 과일을 입력하세요 : ");
        String fruit = sc.nextLine();

        // xxx의 가격은 0000원 입니다.
        int apple = 10000;
        int banana = 5800;
        int peach = 8000;
        int kiwi = 5000;

        switch (fruit) {
            case "사과":
                System.out.println(fruit + "의 가격은 " + apple + "원 입니다.");
                break;
            case "바나나":
                System.out.println(fruit + "의 가격은 " + banana + "원 입니다.");
                break;
            case "키위":
                System.out.println(fruit + "의 가격은 " + kiwi + "원 입니다.");
                break;
            case "복숭아":
                System.out.println(fruit + "의 가격은 " + peach + "원 입니다.");
                break;
            default:
                System.out.println("입력이 잘못되었습니다.");
                break;
        }
    }

    public void method3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1~12 중 하나를 입력하세요. : ");
        int num1 = sc.nextInt();
        sc.nextLine();

        switch (num1) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.println("입력하신 " + num1 + "월은 31일까지 있습니다.");
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.println("입력하신 " + num1 + "월은 30일까지 있습니다.");
                break;
            case 2:
                System.out.println("입력하신 " + num1 + "월은 28/29일까지 있습니다.");
                break;
            default:
                System.out.println("입력하신 " + num1 + " 값은 맞지 않습니다.");
        }
    }

    public void method4() {
        // 키보드로 입력한 숫자가 짝수인지 홀수인지 출력
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자를 입력해주세요 : ");
        int num1 = sc.nextInt();
        sc.nextLine();
        switch (num1 % 2) {
            case 0:
                System.out.println("입력하신 숫자 " + num1 + "은 짝수입니다.");
                break;
            default:
                System.out.println("입력하신 숫자 " + num1 + "은 홀수입니다.");
        }
    }

    public void method5() {
        // 주민번호를 입력받고 남자인지 여자인지 성별 출력
        Scanner sc = new Scanner(System.in);
        System.out.print("주민등록번호를 입력해주세요. :  ");
        String number = sc.nextLine();

        char ch = number.substring(7, 8).charAt(0);
        switch (ch) {
            case '1', '3':
                System.out.println("입력하신 주민등록번호의 주인은 남자입니다.");
                break;
            case '2', '4':
                System.out.println("입력하신 주민등록번호의 주인은 여자입니다.");
                break;
            default:
                System.out.println("잘못된 입력값입니다.");
                break;
        }
    }

    public void method6() {
        // 사용자로부터 M 또는 F를 입력받아 남자인지 여자인지 출력
        Scanner sc = new Scanner(System.in);
        System.out.print("성별을 입력해주세요 (M/F) : ");
        char ch = sc.nextLine().charAt(0);

        switch (ch) {
            case 'M', 'm':
                System.out.println("입력하신 값은 남자입니다.");
                break;
            case 'F', 'f':
                System.out.println("입력하신 값은 여자입니다.");
                break;
            default:
                System.out.println("잘못된 값을 입력하셨습니다.");
                break;
        }

    }

    public void method7() {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. 정수 두 개와 연산기호");
        System.out.println("2. KH 과일가게");
        System.out.println("3. 마지막 날");
        System.out.println("4. 짝수/홀수");
        System.out.println("5. 주민번호 성별");
        System.out.println("6. MF 성별");
        System.out.println("7. 종료");
        System.out.println("메뉴 번호 : ");

        int menu = sc.nextInt();

        switch (menu) {
            case 1:
                System.out.println("1. 정수 두 개와 연산기호");
                method1();
                break;
            case 2:
                System.out.println("2. KH 과일가게");
                method2();
                break;
            case 3:
                System.out.println("3. 마지막 날");
                method3();
                break;
            case 4:
                System.out.println("4. 짝수/홀수");
                method4();
                break;
            case 5:
                System.out.println("5. 주민번호 성별");
                method5();
                break;
            case 6:
                System.out.println("6. MF 성별");
                method6();
                break;
            case 7:
                System.out.println("7. 종료");
                break;
            default:
                System.out.println("입력된 값이 잘못 되었습니다.");
        }
    }
}
