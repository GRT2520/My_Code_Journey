package Sorting;

import java.util.Arrays;

import static Sorting.Selection_sort.swap;

public class Cyclic_Sort {
    static void main(String[] args) {
      int [] arr = {3,5,2,1,4};
      sort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void sort(int [] arr){
        int i = 0;
        while (i < arr.length){
            int correct_index =  arr[i] - 1;
            if (arr[i]!=arr[correct_index]){
                swap(arr , i , correct_index);
            }
            else {
                i++;
            }
        }
    }
}
