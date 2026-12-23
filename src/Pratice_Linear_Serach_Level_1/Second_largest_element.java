package Pratice_Linear_Serach_Level_1;

public class Second_largest_element {
    static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 34, 1};
//        int[] arr = {10,10,10};
        System.out.println(second(arr));
    }
    static int second(int [] arr){
        int largest = Integer.MIN_VALUE;
        int second_largest = Integer.MIN_VALUE;
        for (int num :arr){
            if (num > largest){
                second_largest = largest;
                largest = num;
            }
            else if (num > second_largest) {
                second_largest = num;        // beats second place only
            }
        }
        return second_largest;
    }
}
