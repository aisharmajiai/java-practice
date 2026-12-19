package com.practice.logical;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MoveZeros {
   //
    public static void moveZeros(int[] arr) {
        if (arr == null || arr.length == 0) {
            return; // Handle empty or null array
        }
        int n = arr.length;
        int[] result = new int[n];
        int j = 0;
        for (int i = 0; i< arr.length; i++){
            if( arr[i] == 0) {
                result[n - 1] = 0;
                n--;
            } else if(n > j){
                result[j] = arr[i];
                j++;
            }
        };
        System.out.println("Result array: "+ Arrays.toString(result));
    }
    // Methods to move zeros to the end of the array in-place
    public static void moveZerosUsingSameArray(int[] arr) {
        if (arr == null || arr.length == 0) {
            return; // Handle empty or null array
        }
        int writeIndex = 0;

        for (int readIndex = 0; readIndex < arr.length; readIndex++){
            if( arr[readIndex] != 0) {
                arr[writeIndex] = arr[readIndex];
                writeIndex++;
            }
        }
        // Fill the remaining positions with zeros
        for (int i = writeIndex; i < arr.length; i++) {
            arr[i] = 0;
        }
        System.out.println("Result array: "+ Arrays.toString(arr));
    }
    // Method to move zeros to the end of the array using Java Streams
    private static void moveZeorsUsingStreams(int[] arr) {
        int[] result = IntStream.concat(
                Arrays.stream(arr).filter(n -> n != 0),
                Arrays.stream(arr).filter(n -> n == 0)
        ).toArray();

        System.out.println(Arrays.toString(result));
     }

     public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0};
        System.out.println("Original array: " + Arrays.toString(arr));
        moveZeros(arr);
        moveZerosUsingSameArray(arr);


        moveZeorsUsingStreams(arr);
    }
     
}
