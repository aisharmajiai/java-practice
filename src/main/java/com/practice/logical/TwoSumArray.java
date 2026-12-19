package com.practice.logical;

import java.util.HashMap;
import java.util.Map;

public class TwoSumArray {

    // Find two indices in an array such that their values sum up to a target value
    public static int[] twoSum(int[] nums, int target) {
       if (nums == null || nums.length < 2) {
            return new int[]{}; // Not enough elements to find a pair
        }
        Map<Integer, Integer> numToIndexMap = new HashMap<>();
        for( int i =0;  i < nums.length; i++) {
            int complement  = target -nums[i];

            Integer previousIndex = numToIndexMap.get(complement);

            if(previousIndex != null) {
                return new int[]{previousIndex, i};
            }

            numToIndexMap.put(nums[i], i);
        }
        return new int[]{}; // No solution found
    }
    
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 3, 15};
        int target = 10;
        int[] result = TwoSumArray.twoSum(nums, target);
        if (result.length == 2) {
            System.out.println("Indices of the two numbers that add up to " + target + ": " + result[0] + ", " + result[1]);
        } else {
            System.out.println("No two numbers found that add up to " + target + ": none" );
        }
    }

}
