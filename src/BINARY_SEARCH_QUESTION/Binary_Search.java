package BINARY_SEARCH_QUESTION;

public class Binary_Search {
    static void main(String[] args) {
        int [] arr = {3,5,7,45,87,90};
        int target = 45;
        System.out.println(binary_search(arr , target));
    }
    static int binary_search (int [] arr , int target){
        int start = 0;
        int end = arr.length-1;

        while (start <= end){
            int mid = (start+end)/2;
            //or
//            int mid = start - (start - end)/2;
            if (target < arr[mid]){
                end = mid -1;
            } else if (target > arr[mid]) {
                start = mid +1;
            }
            else return mid;

        }
        return -1;
    }
}
