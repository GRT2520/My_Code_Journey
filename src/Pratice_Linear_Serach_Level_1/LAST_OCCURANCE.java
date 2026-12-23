package Pratice_Linear_Serach_Level_1;

public class LAST_OCCURANCE {
   public static void main(String[] args) {
        int [] arr ={2,5,3,5,8,5,1};
        int target = 8;
       System.out.println(last_occurance(arr,target));
    }

    static int last_occurance(int [] arr , int target){
       int ans = -1;
        for (int i = 0; i <arr.length ; i++) {
            if (arr[i] ==  target){
                ans = i;
            }
        }
        return ans;
    }
}
