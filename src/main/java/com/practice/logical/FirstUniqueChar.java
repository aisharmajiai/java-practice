package com.practice.logical;

import java.util.HashMap;
import java.util.Map;

public class FirstUniqueChar {
    
    // Find the index of the first unique character in a string using an array
    public static int firstUniqChar(String input) {
        if (input == null || input.isEmpty()) {
            return -1; // Return -1 for null or empty string
        }
        int[] charCount = new int[26]; // Assuming only lowercase letters
        for (int i =0; i < input.length(); i++) {
            charCount[input.charAt(i) - 'a']++;
        }
        for (int i = 0; i < input.length(); i++) {
            if (charCount[input.charAt(i) - 'a'] == 1) {
                return i;
            }
        }
        return -1; // No unique character found
    }
    // Find the index of the first unique character using a HashMap
    public static int firstUniqCharUsingHashMap(String input) {
        if (input == null || input.isEmpty()) {
            return -1; // Return -1 for null or empty string
        }
       Map<Character, Integer> charCountMap = new HashMap<>();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }
        for (int i = 0; i < input.length(); i++) {
            if (charCountMap.get(input.charAt(i)) == 1) {
                return i;
            }
        }
        return -1; // No unique character found
    }


    public static void main(String[] args) {
            String str = "leetcode";
            int index = FirstUniqueChar.firstUniqChar(str);
            System.out.println("Index of first unique character: " + index);
            String str2 = "loveleetcode";
            int index2 = FirstUniqueChar.firstUniqCharUsingHashMap(str2);
            System.out.println("Index of first unique character (using HashMap): " + index2);

        }
}
