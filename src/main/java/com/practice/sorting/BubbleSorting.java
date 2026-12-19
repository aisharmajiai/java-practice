package com.microservices.smsservice;

import java.util.Arrays;

public class BubbleSorting {
    

    // Implement bubble sort with an early-exit check.
    public static void bubbleSort(int[] arr){
        if(arr == null || arr.length < 2) {
            return;
        }

        for( int i =0; i < arr.length -1 ; i++) {

            boolean swapped = false;
            for(int j = 0  ; j < arr.length -1 - i; j++){
                if(arr[j] > arr[j + 1] ) {
                    // Swap arr[j] and arr[j + 1]
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }

            }
            // If no two elements were swapped by inner loop, then break
            if(!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {5, 2, 8, 1, 3};

        bubbleSort(arr);

        System.out.println(Arrays.toString(arr));
    }
}
