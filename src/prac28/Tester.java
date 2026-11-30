package prac28;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Tester {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();
        set = new TreeSet<>(set);
        Map<String, String> map = Solution.createMap();
        System.out.println(map);
        System.out.println(Solution.getSameFirstNameCount(map));
        System.out.println(Solution.getSameLastNameCount(map));
    }
}
