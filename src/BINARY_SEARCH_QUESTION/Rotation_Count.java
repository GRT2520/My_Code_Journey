package BINARY_SEARCH_QUESTION;

public class Rotation_Count {
    static void main(String[] args) {
         int [] arr = {4,5,6,7,0,1,2};
        System.out.println(count_Rotation(arr));
    }

     static int count_Rotation(int[] arr) {
       int pivot = find_pivot(arr);
       return pivot + 1;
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
