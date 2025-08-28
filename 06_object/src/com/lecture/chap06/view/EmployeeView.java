package com.lecture.chap06.view;

import com.lecture.chap06.model.vo.Employee;

import java.util.Scanner;

public class EmployeeView {
    private Scanner sc = new Scanner(System.in);

    // 입력 메소드
    public Employee inputEmployee() {
        Employee e = new Employee();

        System.out.println("입력하실 신입사원의 정보를 입력하세요.");
        System.out.print("사원번호 : ");
        e.setEmpNo(sc.nextInt());
        sc.nextLine();

        System.out.print("이름 : ");
        e.setEmpName(sc.nextLine());

        System.out.print("부서 : ");
        e.setDept(sc.nextLine());

        System.out.print("직급 : ");
        e.setJob(sc.nextLine());

        System.out.print("나이 : ");
        e.setAge(sc.nextInt());
        sc.nextLine();

        System.out.print("성별(M/F) : ");
        e.setGender(sc.nextLine().charAt(0));

        System.out.print("연봉 : ");
        e.setSalary(sc.nextInt());
        sc.nextLine();

        System.out.print("성과급 : ");
        e.setBonusPoint(sc.nextDouble());
        sc.nextLine();

        System.out.print("전화번호 : ");
        e.setPhone(sc.nextLine());

        System.out.print("주소 : ");
        e.setAddress(sc.nextLine());

        return e;
    }

    // 출력 메소드
    public void printEmployee(Employee e) {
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
