package lecture.chap01.controller;

import lecture.chap01.model.vo.Child1;
import lecture.chap01.model.vo.Child2;
import lecture.chap01.model.vo.Parent;

public class PolyController {
    public void method() {
//        System.out.println("1. 부모 타입 레퍼런스로 부모 객체를 다루는 경우");
//        Parent p = new Parent();
//        p.printParent();
//
//        System.out.println("2. 자식 타입 레퍼런스로 자식 객체를 다루는 경우");
//        Child1 p1 = new Child1(1, 2, 3);
//        p1.printParent();
//
//        System.out.println("3. 부모 타입 레퍼런스로 자식 객체를 다루는 경우");
//        Parent p2 = new Child2(1, 2, 3);
//
//        System.out.println("4. 자식 타입 레퍼런스로 부모 객체를 다루는 경우");
//        Child2 p3 = new Child2();
//        p3.printParent();

        System.out.println();
        System.out.println("=== 다형성 간단 예제 ===");
        System.out.println();

        // pArr 안에 담긴 객체를 이용해서 printChild1()/printChild2 호출
        Parent[] pArr = {
                new Child1(1, 2, 3),
                new Child2(1, 2, 3)
        };

        for(Parent p : pArr) {
            if(p instanceof Child1) {
                ((Child1)p).printChild1();
            } else if(p instanceof Child2) {
                ((Child2)p).printChild2();
            }
            p.print();
        }
    }
}
