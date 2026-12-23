package Pratice_Linear_Search_Level_4;

public class Kadanes_Algorithim {
    static void main(String[] args) {
//        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
//        int[] arr = {-5, -1, -2};  // all negative, best answer should be -1 (just the single element -1)
        int[] arr = {10, -20, -30};
        int result = execution(arr);
        System.out.println("The Contiginous sub array is" + " :" + result);
    }

    static int execution (int [] arr){
        int current_Sum =arr[0]; ;   /// do not use or u can write int current_Sum =0
        int max_Sum = Integer.MIN_VALUE;

        for (int i = 1; i < arr.length ; i++) {
            if (current_Sum + arr[i] > arr[i]){
                current_Sum += arr[i];
            }
            else {
                current_Sum = arr[i];
            }

            if (current_Sum >max_Sum){
                max_Sum = current_Sum;
            }
        }
        return max_Sum;
    }
}
