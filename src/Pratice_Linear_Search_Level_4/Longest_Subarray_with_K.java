package Pratice_Linear_Search_Level_4;

import java.util.HashMap;

public class Longest_Subarray_with_K {
    static void main(String[] args) {
        int []arr = {10,5,2,7,1,9};
        int k = 15;
        int result = execution(arr , k);
        System.out.println("Longest Subarray with k value is :" + " " + result);

    }

    static int execution(int [] arr , int k){
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int sum =0;
        int max_Len =0;

        for (int i = 0; i < arr.length ; i++) {
            sum += arr[i];
            int earlier_sum = sum -k;
            if (map.containsKey(earlier_sum)){
                int length = i - map.get(earlier_sum);
                if (length > max_Len) {
                     max_Len = length;
                }
            }
            if( !map.containsKey(sum)) {
                map.put(sum,i);
            }
        }
        return max_Len;
    }
}
