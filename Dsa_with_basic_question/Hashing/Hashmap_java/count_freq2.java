package Dsa_with_basic_question.Hashing.Hashmap_java;

import java.util.HashMap;

public class count_freq2 {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 3, 1, 2, 4 };

        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            hm.put(arr[i], hm.getOrDefault(arr[i], 0) + 1);
        }
        System.out.println(hm);

    }
}

// output:{1=2, 2=3, 3=1, 4=1}