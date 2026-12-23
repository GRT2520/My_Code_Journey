package Pratice_Linear_Search_Level_4;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Sort_Colors {
    static void main(String[] args) {
        System.out.println("0 = white || 1 = Red || 2 = Blue");
        int [] arr = {0,1,2,2,1,0,2,1,0,2,1};
        execution(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void execution(int [] arr){
        int low = 0;
        int mid = 0;
        int high = arr.length-1;

        while (mid <= high){
            if (arr[mid]==0){
                int temp = arr[mid];
                arr[mid] = arr[low];
                 arr[low] = temp ;
                low++; mid++;
            }
            else if (arr[mid] == 1) {
                mid++;
            }
            else if (arr[mid]==2) {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high]=temp;
                high--;
            }
        }
    }
}
