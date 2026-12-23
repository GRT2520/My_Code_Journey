package Pratice_Linear_Serach_Level_1;

import java.util.Arrays;

public class ALL_INDICES {
    static void main(String[] args) {
        int [] arr ={2,5,3,5,8,5,1};
        int target = 5;
        System.out.println(countOccurrences(arr,target));
        System.out.println(Arrays.toString(all_indices(arr, target)));
    }
    static int countOccurrences(int[] arr, int target) {
//        int ans = -1;
        int count =0;
        for (int i = 0; i <arr.length ; i++) {
            if (arr[i] ==  target){
//                ans =i;
                count ++;
            }
        }
        return count;
    }



    static int[] all_indices(int []arr ,int target){
        int count = countOccurrences(arr, target);
        int [] ans = new int [count];
        int j =0;
        for (int i = 0; i < arr.length ; i++) {
            if (arr[i] == target){
                ans[j] = i;
                j++;
            }
        }
        return ans;
    }
}

