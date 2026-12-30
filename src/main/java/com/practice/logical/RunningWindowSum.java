package com.practice.logical;

import java.util.Arrays;

public class RunningWindowSum {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int k = 3;

        int[] result = new int[arr.length];
        int windowSum = 0;

        for(int i = 0; i < arr.length; i++){
            windowSum += arr[i];
            if(i >= k){
                windowSum -= arr[i-k];
            }
            result[i] = windowSum;
        }

        System.out.println(Arrays.toString(result));
    }
}
