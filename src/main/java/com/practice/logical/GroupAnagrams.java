package com.practice.logical;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupAnagrams {
    // Method to group anagrams using a HashMap
    public static List<List<String>> groupAnagrams(String[] words) {
        if (words == null || words.length == 0) {
            return List.of(); // Return empty list for null or empty input
        }
        Map<String, List<String>> anagramGroups = new HashMap<>();
        for (String word:  words) {
            char[] charArray = word.toCharArray();
            Arrays.sort(charArray);
            String sortedWord = new String(charArray);
            anagramGroups.computeIfAbsent(sortedWord, k -> new ArrayList<>()).add(word);
        }
        return new ArrayList<>(anagramGroups.values());
       
    }

    // Method to group anagrams using a brute force approach
    public static List<List<String>> groupAnagramsBruteForce(String[] words) {
        if (words == null || words.length == 0) {
            return new ArrayList<>();
        }

        Map<String, List<String>> groups = new HashMap<>();

        for (String word : words) {
            int[] counts = new int[26];

            for (int i = 0; i < word.length(); i++) {
                counts[word.charAt(i) - 'a']++;
            }

            StringBuilder key = new StringBuilder();
            for (int count : counts) {
                key.append('#').append(count);
            }

            groups.computeIfAbsent(key.toString(), ignored -> new ArrayList<>())
                  .add(word);
        }

        return new ArrayList<>(groups.values());
    }

    public static List<List<String>> groupAnagramsWithStreams(String[] words) {
        if(words == null || words.length == 0) {
            return List.of(); // Return empty list for null or empty input
        }
        Map<String, List<String>> anagramGroups = Arrays.stream(words)
            .collect(Collectors.groupingBy(word -> {
                char[] chars = word.toCharArray();
                Arrays.sort(chars);
                return new String(chars);
            },
        LinkedHashMap::new, 
        Collectors.toList()
        ));
        return new ArrayList<>(anagramGroups.values());
    }

    public static void main(String[] args) {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        List<List<String>> groupedAnagrams = groupAnagrams(words);
        System.out.println("Grouped Anagrams: " + groupedAnagrams);

        List<List<String>> groupedAnagramsBruteForce = groupAnagramsBruteForce(words);
        System.out.println("Grouped Anagrams (Brute Force): " + groupedAnagramsBruteForce);

        List<List<String>> groupedAnagramsWithStreams = groupAnagramsWithStreams(words);
        System.out.println("Grouped Anagrams (Using Streams): " + groupedAnagramsWithStreams);
    }
}
