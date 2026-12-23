package Pratice_Linear_Search_Level_4;

import java.util.Arrays;
import java.util.Deque;
import java.util.LinkedList;

public class Sliding_Window {
    static void main(String[] args) {
        int [] arr = {1,3,-1,-3,5,3,6,7};
        int k = 3;
        System.out.println(Arrays.toString(execution(arr , k)));
    }

    static int [] execution (int [] arr , int k){
        Deque<Integer> deque = new LinkedList<>();
        int num_window = arr.length - k+1;
        int [] result = new int [num_window];
        int result_Index = 0;

        for (int i = 0; i < arr.length ; i++) {
            while (!deque.isEmpty() && arr[deque.peekLast()] < arr[i]){
                deque.removeLast();
            }

            deque.addLast(i);

            if (deque.peekFirst() < (i-k+1)){
                deque.removeFirst();
            }

            if (i >= k-1){
                result[result_Index] = arr[deque.peekFirst()];
                result_Index++;
            }
        }
        return result;
    }
}
