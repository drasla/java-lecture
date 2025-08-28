package com.lecture;

import java.util.Scanner;

public class G_Triple {
    public void method() {
        Scanner sc = new Scanner(System.in);
        System.out.println("숫자를 입력하세요");
        int num = sc.nextInt();
        sc.nextLine();

        System.out.println(num % 2 == 0 ? "짝수입니다." : "홀수입니다.");
    }

    public void method2() {
        Scanner sc = new Scanner(System.in);
        System.out.println("숫자를 입력하세요.");
        int num = sc.nextInt();
        sc.nextLine();
        System.out.println(num > 0 ? "양수입니다" : (num == 0 ? "0 입니다" : "음수입니다."));
    }
}
