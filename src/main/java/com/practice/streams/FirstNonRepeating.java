package com.practice.streams;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeating {
    // Find the First Non-Repeating Character in a String. Return -1 if None Exists
    public static int firstNonRepeatingCharacter(String str) {
        int[] charCount = new int[256]; // Assuming ASCII characters

        // Count the occurrences of each character
        for (char c : str.toCharArray()) {
            charCount[c]++;
        }

        // Find the first character with a count of 1
        for (int i = 0; i < str.length(); i++) {
            if (charCount[str.charAt(i)] == 1) {
                return i; // Return the index of the first non-repeating character
            }
        }

        return -1; // Return -1 if no non-repeating character exists
    }

    public static int firstNonRepeatingUsingHashMap(String str) {
        Map<Character, Integer> charCountMap = new HashMap<>();

        // Count the occurrences of each character
        for (char c : str.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Find the first character with a count of 1
        for (int i = 0; i < str.length(); i++) {
            if (charCountMap.get(str.charAt(i)) == 1) {
                return i; // Return the index of the first non-repeating character
            }
        }

        return -1; // Return -1 if no non-repeating character exists
    }
    public static int firstNonRepeatingUsingLinkedHashMap(String str) {
        Map<Character, Integer> charCountMap = new java.util.LinkedHashMap<>();

        // Count the occurrences of each character
        for (char c : str.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Find the first character with a count of 1
        for (java.util.Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            if (entry.getValue() == 1) {
                return str.indexOf(entry.getKey()); // Return the index of the first non-repeating character
            }
        }

        return -1; // Return -1 if no non-repeating character exists
    }

    public static int firstNonRepeatingUsingStream(String str) {
        return java.util.stream.IntStream.range(0, str.length())
                .filter(i -> str.chars().filter(c -> c == str.charAt(i)).count() == 1)
                .findFirst()
                .orElse(-1);
    }

    public static void main(String[] args) {
        String input = "swiss";
        int index = firstNonRepeatingUsingLinkedHashMap(input);
        if (index != -1) {
            System.out.println("First non-repeating character: " + input.charAt(index) + " at index " + index);
        } else {
            System.out.println("No non-repeating character found. "+"Returning -1");
        }
    }

}
