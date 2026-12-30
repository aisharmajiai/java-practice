package com.practice.logical;

import java.util.Arrays;

public class KadaneAlgoMaxSubarraySum {
    
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        int maxSum = arr[0];
        int currentSum = arr[0];

        int start = 0;
        int end = 0;
        int tempStart = 0;

        // Continuing the existing subarray gives a smaller sum.
        // Starting a new subarray at the current index gives a larger sum.
        
        for(int i = 1; i < arr.length; i++){

            if(currentSum + arr[i] < arr[i]){
                currentSum = arr[i];
                tempStart = i;
            } else {
                currentSum += arr[i];
            }

            if(currentSum > maxSum){
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }
        }

        System.out.println("max sum: "+maxSum);
        System.out.println("Indices: ["+ start +", "+ end +"]");
        System.out.println(Arrays.toString(Arrays.copyOfRange(arr, start, end + 1)));
    }
}
