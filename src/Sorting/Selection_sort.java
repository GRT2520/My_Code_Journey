package Sorting;

import java.util.Arrays;

public class Selection_sort {
    static void main(String[] args) {
        int [] arr = {3,5,4,2,6,1};
        selection(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void selection(int[] arr){
        for (int i = 0; i < arr.length ; i++) {
            int last = arr.length-i-1;
            int max_Index = getMax(arr ,0 , last);
            swap(arr,max_Index,last);
        }
    }

    static void swap(int[] arr , int first , int second){
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }

    static int getMax(int[] arr , int start , int end){
        int max = start;
        for (int i = start; i < end ; i++) {
            if (arr[max]<arr[i]){
                max = i;
            }
        }
        return max;
    }
}
