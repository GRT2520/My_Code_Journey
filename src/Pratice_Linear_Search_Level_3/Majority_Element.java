package Pratice_Linear_Search_Level_3;

import java.util.HashMap;

public class Majority_Element {
    static void main(String[] args) {
        int [] arr = {2, 2, 1, 1, 1, 2, 2};
        System.out.println(execution(arr));
    }
    static int execution(int [] arr){
        HashMap<Integer,Integer>map= new HashMap<>();
        for (int num : arr) {
            int currentCount = map.getOrDefault(num, 0);   // get existing count, or 0 if new
            map.put(num, currentCount + 1);                 // update count by 1


        }
        for (int key : map.keySet()) {
            int count = map.get(key);
            // check something here
            int n = arr.length;;
            if (count > n/2){
                return key;
            }
        }
        return -1;
    }
}
