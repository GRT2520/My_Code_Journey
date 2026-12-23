package BINARY_SEARCH_QUESTION;

public class Peak_Index_Mountainarrray {
    static void main(String[] args) {
    int [] arr = {1,3,5,7,6,4,2,0};
        System.out.println(execuiton(arr));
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
