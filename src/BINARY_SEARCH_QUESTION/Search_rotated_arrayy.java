package BINARY_SEARCH_QUESTION;

public class Search_rotated_arrayy {
    static void main(String[] args) {
     int [] arr = {4,5,6,7,0,1,2};
        System.out.println(find_pivot(arr));
     int[] nums = {};
    }

    public int search(int[] nums , int target){
        int pivot = find_pivot(nums);

        //if u did not find the pivot it means array is not rotated
        if (pivot == -1){
            //just do normal binary search
            return binary_search(nums , target , 0 , nums.length-1);
        }
        //if pivot found u have found 2 acesending sorted array
        if (nums[pivot] == target) return pivot; // case 1

        //case 2
        if (target >= nums[0]) return binary_search(nums , target , 0 , pivot-1);

        return binary_search(nums , target , pivot+1 , nums.length-1);
    }



    static int find_pivot(int [] arr){
        int start = 0;
        int end = arr.length-1;

        while (start <= end){
            int mid = start + (end - start)/2;
            //4 cases over here
            if (mid < end && arr[mid] > arr[mid+1]) return mid;
            if (mid > start && arr[mid] < arr[mid-1]) return mid-1;
            if(arr[mid] <= arr[start]){
                end = mid-1;
            }
            else {
                start = mid +1;
            }
        }
        return  -1;
    }

    static int binary_search (int [] arr , int target , int start , int end){


        while (start <= end){
            int mid = (start+end)/2;
            //or
//            int mid = start + (start - end)/2;
            if (target < arr[mid]){
                end = mid -1;
            } else if (target > arr[mid]) {
                start = mid +1;
            }
            else return mid;

        }
        return -1;
    }
    static int find_pivot_duplicate(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // 4 cases
            if (mid < end && arr[mid] > arr[mid + 1]) return mid;
            if (mid > start && arr[mid] < arr[mid - 1]) return mid - 1;

            // if start, mid, end are equal, skip duplicates
            if (arr[mid] == arr[start] && arr[mid] == arr[end]) {
                // check if start is the pivot
                if (start < end && arr[start] > arr[start + 1]) return start;
                start++;

                // check if end is the pivot
                if (end > start && arr[end] < arr[end - 1]) return end - 1;
                end--;
            }
            // left side is sorted, so pivot must be in the right
            else if (arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])) {
                start = mid + 1;
            }
            // otherwise pivot is in the left
            else {
                end = mid - 1;
            }
        }
        return -1;
    }
}
