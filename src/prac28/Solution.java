package prac28;

import java.util.*;

public class Solution {
    public static Map<String, String> createMap(){
        Map<String, String> map = new HashMap<>();
        map.put("Иванов", "Иван");
        map.put("Петров", "Пётр");
        map.put("Сидоров", "Иван");
        map.put("Смирнов", "Алексей");
        map.put("Кузнецов", "Мария");
        map.put("Попов", "Иван");
        map.put("Васильев", "Мария");
        map.put("Соколов", "Дмитрий");
        map.put("Михайлов", "Алексей");
        map.put("Новиков", "Сергей");
        return map;
    }
    public static int getSameFirstNameCount(Map<String, String> map){
        Map<String, Integer> count = new HashMap<>();
        int counts = 0;
        for(String s: map.values()){
            count.put(s, 0);
        }
        for(String s: map.values()){
            count.put(s, count.get(s)+1);
        }
        for(String s: count.keySet()){
            if(count.get(s).compareTo(2) >= 0){
                counts += count.get(s);
            }
        }
        return counts;
    }

    public static int getSameLastNameCount(Map<String, String> map){
        return map.size();
    }
}
