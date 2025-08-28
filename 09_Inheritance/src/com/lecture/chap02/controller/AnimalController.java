package com.lecture.chap02.controller;

import com.lecture.chap02.model.vo.Animal;
import com.lecture.chap02.model.vo.Dog;
import com.lecture.chap02.model.vo.Snake;

public class AnimalController {
    public void method() {
        Animal a = new Animal("강아지", 9, 6.3);
//        System.out.println(a.inform());

        Dog d = new Dog("초코", 1, 5.2, 50, "장모");
//        System.out.println(d.inform());
        System.out.println(d);

        Snake s = new Snake("방울이", 5, 10.2, "빗살");
//        System.out.println(s.inform());
    }
}
