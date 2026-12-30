package com.practice.logical;

import java.util.Arrays;

public class SlidingWindowMaxSumSubArray {

    public static void main(String[] args){

        int[] arr = {2, 1, 5, 1, 3, 7};
        int k = 3;

        int[] max = new int[2];
        int windowSum = 0;

        // first window
        for(int i = 0; i < k; i++){
            windowSum += arr[i];
        }

        int maxSum = windowSum;
        max[0] = 0; 
        max[1] = k -1;

        // next Sliding windows
        for(int i = k; i < arr.length; i++){
            windowSum += arr[i] - arr[i - k];

            if(windowSum > maxSum  ){
                maxSum = windowSum;
                max[0] = i - k + 1;
                max[1] = i;

            }
        }

        System.out.println("Max sum : " + maxSum);
        System.out.println("Indices: "+Arrays.toString(max));
        System.out.println("Subarray:"+ Arrays.toString(Arrays.copyOfRange(
            arr, max[0], max[1] + 1)));
    }
}
