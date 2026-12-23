package BINARY_SEARCH_QUESTION;

public class Infinite_array {
    static void main(String[] args) {
       int [] arr = {3,5,7,8,9,12,15,26,30,39,45,68,75,77,80,85,91,97,99,100};
       int target = 15;
        System.out.println(finding_range(arr,target));
    }

    static int finding_range(int [] arr , int target){
        // first find the range
        // first start with a box of size 2
        int start =0 ;
        int end = 1;

        // condition for the target to lie in the range
        while (target > arr[end]){
            int temp = end + 1;
            // double the box value
            // end = previous end + size of box * 2
            end = end + (end - start + 1) *2 ;
            start = temp;
        }
        return execuction(arr , target , start , end);
    }
    static int execuction(int [] arr , int target , int start , int end)
        {
        while (start <= end){
            int mid = start + (end - start)/2;

            if (target < arr[mid]){
                end = mid -1 ;
            } else if (target > arr[mid]) {
                start = mid + 1;
            }
            else {
                return mid;
            }
        }
        return -1;
    }
}
