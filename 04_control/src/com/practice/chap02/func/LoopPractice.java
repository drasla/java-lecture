package com.practice.chap02.func;

import java.util.Scanner;

public class LoopPractice {
    public void practice1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1이상의 숫자를 입력하세요 : ");
        int user = sc.nextInt();

        if (user >= 1) {
            for (int i = 1; i <= user; i++) {
                System.out.print(i + " ");
            }
        } else {
            System.out.println("1 이상의 숫자를 입력해주세요.");
        }
    }

    public void practice2() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("1이상의 숫자를 입력하세요 : ");
            int user = sc.nextInt();
            if (user >= 1) {
                for (int i = 1; i <= user; i++) {
                    System.out.print(i + " ");
                }
                break;
            } else {
                System.out.println("1 이상의 숫자를 입력해주세요.");
            }
        }
    }

    public void practice3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1이상의 숫자를 입력하세요 : ");
        int user = sc.nextInt();

        if (user >= 1) {
            for (int i = user; i >= 1; i--) {
                System.out.print(i + " ");
            }
        } else {
            System.out.println("1 이상의 숫자를 입력해주세요.");
        }
    }

    public void practice4() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("1이상의 숫자를 입력하세요 : ");
            int user = sc.nextInt();
            if (user >= 1) {
                for (int i = user; i >= 1; i--) {
                    System.out.print(i + " ");
                }
                break;
            } else {
                System.out.println("1 이상의 숫자를 입력해주세요.");
            }
        }
    }

    public void practice5() {
        Scanner sc = new Scanner(System.in);

        System.out.print("정수를 하나 입력하세요 : ");
        int num = sc.nextInt();

        int sum = 0;
        int i = 1;
        while(i <= num){
            sum += i;
            if(i != num) {
                System.out.print(i + " + ");
            } else {
                System.out.print(i + " = " + sum);
            }
            i++;
        }
    }

    public void practice6() {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 숫자 : ");
        int num1 = sc.nextInt();
        System.out.print("두 번째 숫자 : ");
        int num2 = sc.nextInt();

        if(num1 >= 1 && num2 >= 1) {
            int max = 0;
            int min = 0;

            if(num1 > num2) {
                max = num1;
                min = num2;
            } else {
                max = num2;
                min = num1;
            }

            for(int i = min; i <= max; i++) {
                System.out.print(i + " ");
            }
        } else {
            System.out.println("1 이상의 숫자를 입력해주세요.");
        }
    }

    public void practice7() {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.print("첫 번째 숫자 : ");
            int num1 = sc.nextInt();
            System.out.print("두 번째 숫자 : ");
            int num2 = sc.nextInt();

            if(num1 >= 1 && num2 >= 1) {
                int max = 0;
                int min = 0;

                if(num1 > num2) {
                    max = num1;
                    min = num2;
                } else {
                    max = num2;
                    min = num1;
                }

                for(int i = min; i <= max; i++) {
                    System.out.print(i + " ");
                }
                break;
            } else {
                System.out.println("1 이상의 숫자를 입력해주세요.");
            }
        }
    }

    public void practice8() {
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자 : ");
        int num = sc.nextInt();

        System.out.printf("===== %d단 =====\n", num);
        for(int i = 1; i < 10; i++) {
            System.out.printf("%d * %d = %d%n", num, i, (num * i));
        }
    }

    public void practice9() {
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자 : ");
        int num = sc.nextInt();

        if(num <= 9) {
            for(int i = num; i < 10; i++) {
                System.out.printf("===== %d단 =====\n", i);
                for(int j = 1; j <= 9; j++) {
                    System.out.printf("%d * %d = %d%n", i, j, (i * j));
                }
                System.out.println();
            }
        } else {
            System.out.println("9 이하의 숫자만 입력해주세요.");
        }
    }

    public void practice10() {
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.print("숫자 : ");
            int num = sc.nextInt();

            if(num <= 9) {
                for(int i = num; i < 10; i++) {
                    System.out.printf("===== %d단 =====\n", i);
                    for(int j = 1; j <= 9; j++) {
                        System.out.printf("%d * %d = %d%n", i, j, (i * j));
                    }
                    System.out.println();
                }
                break;
            } else {
                System.out.println("9 이하의 숫자만 입력해주세요.");
            }
        }
    }

    public void practice11() {
        Scanner sc = new Scanner(System.in);
        System.out.print("시작 숫자 : ");
        int start = sc.nextInt();
        System.out.print("공차 : ");
        int num = sc.nextInt();

        for(int i = 0; i < 10; i++) {
            System.out.print(start + " ");
            start += num;
        }

//		for(int i = 0; i < 10; i++) {
//			System.out.print(num * i + start + " ");
//		}

//		int count = 0;
//		for(int i = start; ; i += num) {
//			System.out.print(i + " ");
//			count++;
//
//			if(count == 10) {
//				break;
//			}
//		}
    }
}
