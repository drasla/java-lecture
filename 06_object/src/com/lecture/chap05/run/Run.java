package com.lecture.chap05.run;

import com.lecture.chap05.model.vo.Employee;

import java.util.Scanner;

public class Run {
    public static void main(String[] args) {
        Employee e = new Employee();
        Scanner sc = new Scanner(System.in);

        System.out.println("입력하실 신입사원의 정보를 입력하세요.");
        System.out.print("사원번호 : ");
        int empNo = sc.nextInt();
        sc.nextLine();
        e.setEmpNo(empNo);

        System.out.print("이름 : ");
        String empName = sc.nextLine();
        e.setEmpName(empName);

        System.out.print("부서 : ");
        String deptName = sc.nextLine();
        e.setDept(deptName);

        System.out.print("직급 : ");
        String job = sc.nextLine();
        e.setJob(job);

        System.out.print("나이 : ");
        int age = sc.nextInt();
        sc.nextLine();
        e.setAge(age);

        System.out.print("성별(M/F) : ");
        char gender = sc.nextLine().charAt(0);
        e.setGender(gender);

        System.out.print("연봉 : ");
        int salary = sc.nextInt();
        sc.nextLine();
        e.setSalary(salary);

        System.out.print("성과급 : ");
        double bonusPoint = sc.nextDouble();
        sc.nextLine();
        e.setBonusPoint(bonusPoint);

        System.out.print("전화번호 : ");
        String phone = sc.nextLine();
        e.setPhone(phone);

        System.out.print("주소 : ");
        String address = sc.nextLine();
        e.setAddress(address);

        System.out.println("===========================");
        System.out.println("사원번호 : " + e.getEmpNo());
        System.out.println("이름 : " + e.getEmpName());
        System.out.println("부서 : " + e.getDept());
        System.out.println("직급 : " + e.getJob());
        System.out.println("나이 : " + e.getAge());
        System.out.println("성별 : " + e.getGender());
        System.out.println("연봉 : " + e.getSalary());
        System.out.println("성과급 : " + e.getBonusPoint());
        System.out.println("전화번호 : " + e.getPhone());
        System.out.println("주소 : " + e.getAddress());

    }
}
