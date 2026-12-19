package com.practice.logical;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {
    // Method to find the length of the longest substring without repeating characters
    // This method uses a sliding window approach with a HashSet to track characters in the current substring.
    public static int lengthOfLongestSubstring(String input) {
        if (input == null || input.isEmpty()) {
            return 0; // Return 0 for null or empty input
        }

        int maxLength = 0;
        int left = 0;
        Set<Character> charSet =new HashSet<Character>();
        
        for(int right = 0; right < input.length(); right++) {
            while(charSet.contains(input.charAt(right))) {
                charSet.remove(input.charAt(right));
                left++;
            }

            charSet.add(input.charAt(right));
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }

    public static void main(String[] args) {
        String input = "abcabcbb";
        int length = lengthOfLongestSubstring(input);
        System.out.println("The length of the longest substring without repeating characters is: " + length);
    }
}
