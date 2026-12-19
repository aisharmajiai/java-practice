package com.practice.logical;

import java.util.Arrays;
import java.util.Comparator;

public class SecondLargest {
    public static void main(String[] args) {
        System.out.println("This is a sample class.");
        int[] arr ={3,546,442,322,89,22,11,43, 546, 89, 22, 11, 43};
     
        Integer secondLargest = SecondLargest.findSecondLargest(arr);
        System.out.println("Second largest number: " + secondLargest);

        Integer secondLargestUsingStream = SecondLargest.findSecondLargestUsingStream(arr);
        System.out.println("Second largest number using stream: " + secondLargestUsingStream);
    }

    // Method to find the second largest number in an array
    public static Integer findSecondLargest(int[] arr) {

        if(arr == null || arr.length <2) {
            return null; // Not enough elements to find second largest
        }
        int largestNumber = arr[0];
        Integer secondLargestNumber = null;
        for (int num : arr) {
            if (num > largestNumber) {
                secondLargestNumber = largestNumber;
                largestNumber = num;
            } else if (num < largestNumber && (secondLargestNumber == null || num > secondLargestNumber)) {
                secondLargestNumber = num;
            }
        }

        return secondLargestNumber;

    }
    // Method to find the second largest number in an array using Java Streams
    public static Integer findSecondLargestUsingStream(int[] arr) {
        if (arr == null || arr.length < 2) {
            return null; // Not enough elements to find second largest
        }

        return Arrays.stream(arr)
                .boxed()
                .distinct() // Remove duplicates
                .sorted(Comparator.reverseOrder())   // Sort in descending order

                .skip(1) // Skip the largest element
                .findFirst() // Get the second largest element
                .orElse(null); // Return null if not found
    }
}
