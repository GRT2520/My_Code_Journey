package Pratice_Linear_Search_Level_2;

import java.util.Arrays;

public class Move_zero {
    static void main(String[] args) {
    int arr [] ={1,0,2,0,7,9,0,13};
    execution(arr);
        System.out.println(Arrays.toString(arr));
//        System.out.println(execution(arr));
//        System.out.println(Arrays.toString(execution(arr);));
    }


    static void execution(int []arr ){
        int j=0;
        /// Step 1: shift all non-zero values to the front, in order
        for (int i = 0; i < arr.length ; i++) {
            if (arr[i] != 0) {
                arr[j] = arr[i];
                j++;
            }
        }
        /// Step 2: fill remaining positions with zero
        for (int k = j; k < arr.length; k++) {
            arr[k] = 0;
        }
    }
}
