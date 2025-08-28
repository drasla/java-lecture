package com.lecture;

import java.util.Scanner;

public class E_Scanner {
    public void input1() {
        Scanner sc = new Scanner(System.in);
        System.out.println("이름을 입력하세요 : ");
        String name = sc.nextLine();
        System.out.println(name);
        System.out.println("나이를 입력하세요 : ");
        int age = sc.nextInt();
        System.out.println(age);
        System.out.println("키를 입력하세요 : ");
        double height = sc.nextDouble();
        System.out.println(height);
    }

    public void input2() {
        Scanner sc = new Scanner(System.in);

        System.out.print("이름을 입력하세요 : ");
        String name = sc.nextLine();

        System.out.print("나이를 입력하세요 : ");
        String age = sc.nextLine();

        System.out.print("주소를 입력하세요 : ");
        String address = sc.nextLine();

        System.out.print("성별을 입력하세요 : ");
//        String gender = sc.nextLine();
//        char chGender = gender.charAt(0);
        char chGender = sc.nextLine().charAt(0);

        System.out.printf("이름 : %s\n나이 : %d\n주소 : %s\n성별 : %s", name, Integer.parseInt(age), address, chGender);
    }
}