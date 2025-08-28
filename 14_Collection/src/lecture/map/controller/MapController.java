package lecture.map.controller;

import lecture.map.model.vo.Snack;

import java.util.*;

public class MapController {
    public void doMap() {
        HashMap<String, Snack> map = new HashMap<String, Snack>();
        Snack value1 = map.put("새우깡", new Snack("짠맛", 1500));
        Snack value2 = map.put("다이제", new Snack("단맛", 2500));
        Snack value3 = map.put("포테토칩", new Snack("짠맛", 1500));
        Snack value4 = map.put("고소미", new Snack("단맛", 1000));

        System.out.printf("%s %s %s %s\n", value1, value2, value3, value4);
        System.out.println(map);

        Snack value5 = map.put("새우깡", new Snack("매운맛", 1500));
        System.out.println(value5);
        System.out.println(map);

        System.out.println(map.containsKey("새우깡"));

        Set<String> set1 = map.keySet();
        Iterator<String> it1 = set1.iterator();
        while (it1.hasNext()) {
            String key = it1.next();
            System.out.println(key + " : " + map.get(key));
        }

        Set<Map.Entry<String, Snack>> set2 = map.entrySet();
        Iterator<Map.Entry<String, Snack>> it2 = set2.iterator();
        while (it2.hasNext()) {
            Map.Entry<String, Snack> entry = it2.next();
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        Snack remove1 = map.remove("다이제");
        System.out.println(remove1);
        System.out.println("map : " + remove1);

        Snack remove2 = map.remove("감자깡");
        System.out.println(remove2);
        System.out.println("map : " + remove2);

        boolean remove3 = map.remove("고소미", new Snack("단맛", 1000));
        System.out.println(remove3);
        System.out.println("map : " + remove3);

        System.out.println(map.isEmpty());
        map.clear();
        System.out.println(map.isEmpty());
    }

    public void doProperties() {
        Properties prop = new Properties();
        Object result1 = prop.setProperty("채소", "오이");
        Object result2 = prop.setProperty("과일", "사과");
        Object result3 = prop.setProperty("간식", "젤리");
        System.out.printf("%s, %s, %s\n", result1, result2, result3);
        System.out.println(prop);

        Object result4 = prop.setProperty("채소", "피망");
        System.out.println(result4);
        System.out.println(prop);

        System.out.println(prop.getProperty("채소"));
        System.out.println(prop.getProperty("견과"));

        System.out.println(prop.getProperty("채소", "땅콩"));
        System.out.println(prop.getProperty("견과", "땅콩"));
    }
}