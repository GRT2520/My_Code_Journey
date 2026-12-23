package BINARY_SEARCH_QUESTION;


import java.util.Arrays;

public class Split_Array_Largest_Sum {
    static void main(String[] args) {
        int [] nums = {7,2,5,10,8};
        Arrays.sort(nums);
    }
    static int Split_array(int [] nums , int m){
        int start = 0;
        int end =0;
        for (int i = 0; i < nums.length ; i++) {
           start = Math.max(start , nums[i]);//in the end of the loops this will contain teh max value in the array
           end += nums[i];
        }

        /// binary serarch
        while (start < end){
            // try for the middle as potential answer
            int  mid = start - (end - start)/2;

            // calculate how many pieces u can divide this in with this max sum
            int sum =0;
            int pieces = 1;

            for(int num : nums){
                if (sum + num > mid){
                    // u cannot add this in sub array make new one
                    // say u add this num in sub array , then sum = num
                    sum = num;
                    pieces++;
                }
                else {
                    sum += num;
                }
            }
            if (pieces > m){
                start = mid + 1;
            }
            else {
                end = mid;
            }
        }
        return end; // here start == end
    }
}
