package com.practice.logical;

public class SearchRotatedArray {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        int left = 0;
        int right = arr.length - 1;
        int result = -1;

        while (left <= right) {
            int mid = left + (right-left)/2;
            if(arr[mid] == target){
                result = mid;
                break;
            }

            // left half is sorted
            if(arr[left] <= arr[mid]){
                if(target >= arr[left] && target < arr[mid]){
                    right = mid -1;
                } else {
                    left = mid + 1;
                }
            }
            else {
                // Right half is sorted
                if(target > arr[mid] && target <= arr[right]){
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }

            
        }
        System.out.println("Index: "+result);
    }
}
