package Pratice_Linear_Search_Level_2;

import java.util.Arrays;

public class Equillibrium_Index {
    static void main(String[] args) {
    int arr [] = {1,3,5,2,2};
        System.out.println(execution(arr));
    }

    static int execution(int [] arr){
        int sum =0;
        for (int i = 0; i < arr.length ; i++) {
            sum += arr[i];
        }
        int left_sum =0;
        for (int i = 0; i < arr.length ; i++) {
            int right_sum = sum - left_sum - arr[i];
            if (left_sum == right_sum){
                return i;
            }
            else {
                left_sum += arr[i];
            }
        }
        return -1;
    }
}
