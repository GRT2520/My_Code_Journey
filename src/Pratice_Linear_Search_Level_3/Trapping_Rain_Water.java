package Pratice_Linear_Search_Level_3;

public class Trapping_Rain_Water {
    static void main(String[] args) {
        int [] height  = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};
        int result = execution(height);
        System.out.println(result);
    }

    static int execution(int height[]){
        int left_max[]= new int [height.length];
        left_max[0]= height[0];
        for (int i = 1; i < height.length; i++) {
            if (height[i] > left_max[i-1]) {
                left_max[i] = height[i];
            } else {
                left_max[i] = left_max[i-1];
            }
        }
        int right_max[] = new int [height.length];
        int n = height.length;
        right_max [n-1] = height[n-1];
        for (int i = n-2; i >= 0; i--) {
            if (height[i] > right_max[i+1]){
                right_max[i] = height[i];
            }
            else {
                right_max[i] = right_max[i+1];
            }
        }
        int water=0;
        int  water_level =0;
        for (int i = 0; i <n ; i++) {
            if (left_max[i] < right_max[i]) {
                water_level = left_max[i];
            } else {
                water_level = right_max[i];
            }
            if (water_level>height[i]){
                water += (water_level-height[i]);
            }
        }

        return water;

//
    }


}
