package com.lecture;

public class A_If {
    public void method1() {
        int a = 6;
        if (a % 2 == 0) {
            System.out.println(a + "는 2의 배수");
            if (a % 3 == 0) {
                System.out.println(a + "는 3의 배수");
            }
        }
        if (a % 4 == 0) {
            System.out.println(a + "는 4의 배수");
        }
    }

    public void method2() {
        int a = 10;
        if (a % 2 == 0) {
            System.out.println(a + "는 짝수");
        } else {
            System.out.println(a + "는 홀수");
        }
    }

    public void method3() {
        int a = 10, b = 20, c = 9;
        int max;

        if (a > b && a > c) {
            max = a;
        } else {
            if (b > c) {
                max = b;
            } else {
                max = c;
            }
        }

        System.out.println("max = " + max);
    }

    public void method4() {
        int age = 22;
        if (age >= 20 && age < 30) {
            System.out.println("20대");
        } else if (age < 20) {
            System.out.println("미성년자");
        } else {
            System.out.println("30대 이상");
        }
    }

    public void method5() {
        int a = 25, b = 15, c = 30, d = 20;
        int min;

        if (a < b && a < c && a < d) {
            min = a;
        } else if (b < c && b < d) {
            min = b;
        } else if (c < d) {
            min = c;
        } else {
            min = d;
        }
        System.out.println("min = " + min);
    }

    public void method6() {
        int age = 25;
        boolean hasLicense = true;

        if (age >= 18 && hasLicense) {
            System.out.println("운전할 수 있습니다.");
        } else {
            System.out.println("운전할 수 없습니다.");
        }
    }

    public void method7() {
        int num = 7;
        String result = (num % 2 == 0 ? "짝수" : "홀수");
        System.out.println("num은 " + result + "입니다.");
    }
}
