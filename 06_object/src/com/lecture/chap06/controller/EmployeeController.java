package com.lecture.chap06.controller;

import com.lecture.chap06.model.vo.Employee;
import com.lecture.chap06.view.EmployeeView;

public class EmployeeController {
    private EmployeeView view = new EmployeeView();

    public void run() {
        Employee e = view.inputEmployee();  // 입력받음
        view.printEmployee(e);              // 출력함
    }
}
