package Linear_Search;

public class Find_Minimum {
    static void main(String[] args) {
        int[] arr ={18,12,-7,3,14,28};
        System.out.println(min(arr));
    }

//    assume arr.length!-0
    static int min(int [] arr){
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < ans){
                ans = arr[i];
            }
        }
        return ans;
    }

}
// if (arr[i] > ans){   ---> in maximum number just change small than sign to bigger than sign
//                ans = arr[i];
//            }