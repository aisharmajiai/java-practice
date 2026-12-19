package com.microservices.smsservice;

import java.util.Arrays;

public class MergeSorting {
    // Merge Sort Algorithm
    public static void mergeSort(int[] arr) {
        if(arr == null || arr.length < 2) {
            return;
        }

        int[] temp = new int[arr.length];
        mergeSort(arr, temp, 0, arr.length - 1);
    }
    // Helper method for recursive merge sort
    private static void mergeSort(int[] arr, int[] temp, int left, int right){
        if(left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(arr, temp, left, mid);
        mergeSort(arr, temp, mid + 1, right);

        merge(arr, temp, left, mid, right);

    }
    // Helper method to merge two sorted subarrays
    private static void merge(int[] arr, int[] temp, int left, int mid, int right){
        
        int i = left;
        int j = mid + 1;
        int k = left;

        while(i<=mid && j<= right) {
            if(arr[i] <= arr[j]) {
                temp[k++] = arr [i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        // Copy any remaining elements from either left or right subarray
        while(i <= mid) {
            temp[k++] = arr[i++];
        }
        while(j <= right) {
            temp[k++] = arr[j++];
        }

        // Copy the merged elements back to the original array
        for(int m = left; m <= right; m++) {
            arr[m] = temp[m];
        }

        
    }
    public static void main(String[] args) {
        int[] arr = {38, 27, 43,13, 3, 9, 10, 17, 39, 45, 55, 1, 2, 4, 5, 6, 7, 8, 11, 12, 13, 14, 15};

        mergeSort(arr);

        System.out.println(Arrays.toString(arr));
    }
}
