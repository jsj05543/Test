package org.example;

import java.util.*;

public class W2Test {


    public String[] fizzBuzz(int a, int b) {
        List<String> list = new ArrayList<>();
        for (int i = a; i <= b; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                list.add("FizzBuzz");
            } else if (i % 5 == 0) {
                list.add("Buzz");
            } else if (i % 3 == 0) {
                list.add("Fizz");
            } else {
                list.add(String.valueOf(i));
            }
        }
        return list.toArray(new String[0]);
    }

    public boolean isPalindrome(String str) {
        int n = str.length();
        for (int i = 0; i < n; i++) {
            if (str.charAt(i) != str.charAt(n - i - 1)) {
                return false;
            }
        }
        return true;
    }

    public boolean isAnagram(String a, String b) {
        if (a.length() != b.length()) return false;

        char[] arr1 = a.toCharArray();
        Arrays.sort(arr1);
        char[] arr2 = b.toCharArray();
        Arrays.sort(arr2);
        return Arrays.equals(arr1, arr2);
    }

    public Map<Character, Integer> countCharacters(String str) {
        Map<Character, Integer> map = new HashMap<>();
        List<String> list = new ArrayList<>();

        for(char s : str.toCharArray()){
            map.put(s, map.getOrDefault(s, 0) + 1);
            System.out.println(map.keySet());
            System.out.println(map.values());
        }
        return map;
    }
}