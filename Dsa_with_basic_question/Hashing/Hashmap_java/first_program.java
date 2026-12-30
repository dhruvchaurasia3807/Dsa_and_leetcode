package Dsa_with_basic_question.Hashing.Hashmap_java;

import java.util.*;

public class first_program {

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();

        map.put("Apple", 10);
        map.put("Banana", 20);
        map.put("Mango", 30);

        System.out.println(map);

        System.out.println(map.get("Apple"));

        System.out.println(map.containsKey("Mango"));

    }
}


// output:
// {Apple=10, Banana=20, Mango=30}
// 10
// true
