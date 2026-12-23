package BINARY_SEARCH_QUESTION;

public class Search_In_Mountain {
    static void main(String[] args) {
      int [] arr = {1,2,3,4,5,3,1};
      int target = 3;
        System.out.println(search(arr , target));
    }
    static int search(int [] arr , int target){
         int peak = execuiton(arr);
         int first_try = order_Agnoistic(arr , target , 0,peak);
         if (first_try!= -1){
             return first_try;
         }
//          try to search in second half
        return order_Agnoistic(arr,target,peak+1 , arr.length-1);
   }

    static int order_Agnoistic(int [] arr , int target , int start , int end){
         start = 0;
         end = arr.length-1;

        //find whether  the array is sorted in ascending or descending
        boolean isAsc = arr[start] < arr[end];
        while (start <= end){
            int mid = (start + end)/2;
            if (arr[mid] == target){
                return mid;
            }
            if (isAsc){
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
            else {
                if (target > arr[mid]){
                    end = mid - 1;
                }
                else {
                    start= mid + 1;
                }
            }
        }
        return -1;
    }
    static int execuiton (int [] arr){
        int start = 0;
        int end = arr.length - 1;

        while (start < end){
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid +1]) {
                // you are in decreasing part of the array
                // this may be answer bit look at left
                end = mid;
            }
            else {
                // you are in ascending part of the array
                start = mid + 1 ; // because we know that mid+1 element > mid element
            }
        }
        // in the end , start == end & pointing to the largest number because of 2 checks above
        // start & end are always trying to find max element in above 2 checks
        //hence . when they are pointing one element , i.e. the max one because i.e. what the checks say
        // more elaboration : at every point of time for start & end , they have the best possible answer till that time
        // & if we are saying that only one item is remaining hence because of above line i.e. is the best possible answer
        return  start ; // or return end both are equal
    }
}
