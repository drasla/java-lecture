package lecture.set.controller;

import lecture.set.model.comparator.SetComparator;
import lecture.set.model.vo.Dog;

import java.util.*;

public class SetController {
    private static class Cat {
        private String name;
        private int age;

        public Cat(String name, int age) {
            this.name = name;
            this.age = age;
        }

        @Override
        public String toString() {
            return "Cat{name='" + name + "', age=" + age + '}';
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Cat cat = (Cat) o;
            return age == cat.age && Objects.equals(name, cat.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, age);
        }
    }

    public void doSet() {
        HashSet<String> set = new HashSet<String>();

        boolean result1 = set.add("바둑이");
        boolean result2 = set.add("누렁이");
        boolean result3 = set.add("흰둥이");
        System.out.printf("%b, %b, %b", result1, result2, result3);
        System.out.println("set : " + set);

        boolean result4 = set.add("누렁이");
        System.out.println("result4 : " + result4);
        System.out.println("set : " + set);

        HashSet<Dog> dogSet = new HashSet<Dog>();
        dogSet.add(new Dog("바둑이", 6.1));
        dogSet.add(new Dog("누렁이", 12.4));
        dogSet.add(new Dog("흰둥이", 3.1));
        System.out.println("dogSet : " + dogSet);

        Set<String> set2 = new LinkedHashSet<String>();
        set2.add("초코");
        set2.add("콩이");
        set2.add("두부");
        set2.add("초코");
        System.out.println("set2 : " + set2);

        set2.add("로이");
        set2.add("공주");
        set2.add("왕자");
        set2.add("조이");
        System.out.println("set2 : " + set2);

        Set<String> set3 = new TreeSet<String>(set2);
        System.out.println("set3 : " + set3);

        TreeSet<String> set4 = new TreeSet<String>(new SetComparator());
        set4.addAll(set2);
        System.out.println("set4 : " + set4);

        System.out.println();

        int[] arr = new int[3];
        for(int arg : arr) {
            System.out.println(arg);
        }

        for(String arg : set4) {
            System.out.println(arg);
        }

        List<String> list = new ArrayList<String>(set4);
        Iterator<String> iterator = list.iterator();
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        ListIterator<String> listIterator = list.listIterator();
        while(listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }


    }

}
