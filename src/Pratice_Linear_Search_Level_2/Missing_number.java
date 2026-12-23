package Pratice_Linear_Search_Level_2;

public class Missing_number {
    static void main(String[] args) {
       int arr[]  = {1,2,4,5};
        System.out.println(missing(arr));
    }
    static  int missing(int [] arr){
        int n = arr.length + 1;
        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        return expectedSum - actualSum;
    }
}
