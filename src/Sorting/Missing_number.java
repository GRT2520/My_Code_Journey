package Sorting;

import static Sorting.Selection_sort.swap;

public class Missing_number {
    static void main(String[] args) {
        int [] arr = {4,3,7,2,5,1};
        System.out.println(missed(arr));
    }

    static int missed(int [] arr){
        int i = 0;
        while (i < arr.length){
            int correct_index =  arr[i] ;
            if (arr[i]!=arr[correct_index]){
                swap(arr , i , correct_index);
            }
            else {
                i++;
            }
        }

        for (int index = 0; index < arr.length ; index++) {
            if (arr[index] != index){
                return index;
            }
        }
        return arr.length;
    }
}
