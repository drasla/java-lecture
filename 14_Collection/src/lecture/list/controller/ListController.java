package lecture.list.controller;

import lecture.list.model.compare.ScoreComparator;
import lecture.list.model.compare.StudentComparator;
import lecture.list.model.vo.Student;

import java.util.ArrayList;
import java.util.List;

public class ListController {
    public void doList() {
        ArrayList<String> list = new ArrayList<>(3);
        list.add(new String("테스트"));
        list.add("도대담");
        list.add("남나눔");
        list.add("ㅋㅋㅋ");
        list.add(1, "두번째");
        list.add(0, "첫번째");
        list.remove(list.size() - 1);
        System.out.println("list : " + list);
        System.out.println("list.size() : " + list.size());

        ArrayList<Student> studentList = new ArrayList<>();
        studentList.add(new Student("박보배", 100));
        studentList.add(new Student("강건강", 50));
        studentList.add(new Student("차청춘", 70));
        studentList.add(new Student("윤예의", 60));
        studentList.add(new Student("차청춘", 70));
        studentList.add(new Student("박보배", 80));
        studentList.add(new Student("정재주", 90));
        System.out.println("studentList : " + studentList);

        studentList.remove(0);
        System.out.println("studentList : " + studentList);
        studentList.remove(new Student("강건강", 50));
        System.out.println("studentList : " + studentList);

        // 점수 내림차순
        studentList.sort(new ScoreComparator());

        // 점수 오름차순 + 이름 내림차순
        studentList.sort(new StudentComparator());

        studentList.set(2, new Student("박도담", 10));
        Student get = studentList.get(2);
        System.out.println("get : " + get);
        List<Student> subList = studentList.subList(0, 3);
        System.out.println("subList : " + subList);

        boolean retain = studentList.retainAll(subList);
        System.out.println("retain : " + retain);
        System.out.println("studentList : " + studentList);

        // contains(Object o): Boolean
        System.out.println(list.contains("문미미"));

        // indexOf(Object o): int
        System.out.println(list.indexOf("문미미"));

        // clear(): void
        list.clear();
        System.out.println(list.size());

        // isEmpty(): boolean
        list.isEmpty();
    }
}
