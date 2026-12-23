package Pratice_Linear_Search_Level_3;

import java.util.Arrays;
import java.util.HashMap;

public class Two_sum {
    static void main(String[] args) {
    int [] arr = {2,7,11,15};
    int target =9;
        System.out.println(Arrays.toString(execution(arr,target)));
    }
    static int [] execution(int [] arr, int target){
        HashMap<Integer,Integer>map = new HashMap<>();
        for (int i = 0; i < arr.length ; i++) {
            int temp = target - arr[i];
            if( map.containsKey(temp)){
                return new int[]{map.get(temp), i};
            }
            else {
                map.put(arr[i], i);
            }
        }
        return new int[] {-1,-1};
    }
}
