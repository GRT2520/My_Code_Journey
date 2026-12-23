package BINARY_SEARCH_QUESTION;

public class FIRST_LAST_POSISITION_ELEMENT {
    static void main(String[] args) {
        int[] nums = {5, 7, 7, 7, 7, 8, 8, 10};
        int target = 7;

        FIRST_LAST_POSISITION_ELEMENT obj = new FIRST_LAST_POSISITION_ELEMENT();
        int[] result = obj.search_Range(nums, target);
        System.out.println("First and last position: [" + result[0] + ", " + result[1] + "]");
    }
   int[] search_Range(int [] nums , int target){
        int [] ans = {-1,-1};
        // check for 1st occurrence if target first
       int start = search(nums,target ,true);
       int end = search(nums , target , false);

       ans[0] = start;
       ans[1] = end ;
       return ans;
   }

    // this function just returns the index value of target
    int search(int [] nums , int target , boolean find_Start_Index){
        int ans = -1;
        int start = 0;
        int end = nums.length-1;
        while (start <= end){
            int mid = start + (end - start)/2;

            if (target < nums[mid]){
                end = mid -1 ;
            } else if (target > nums[mid]) {
                start = mid + 1;
            }
            else { //potential answer was found
                ans = mid;
                if (find_Start_Index  ){
                    end = mid -1;
                }
                else {
                    start = mid +1;
                }
            }
        }
      return ans;
    }
}
