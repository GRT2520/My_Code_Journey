package Pratice_Linear_Search_Level_2;

public class Stocks {
    static void main(String[] args) {
      int arr[] = {7,1,5,3,6,4};
        System.out.println(stock_value(arr));
    }

    static int stock_value(int [] arr){
        int min_price = Integer.MAX_VALUE;
        int max_price =0;
        for (int i = 0; i < arr.length ; i++) {
            int today_price = arr[i];
            if (today_price < min_price){
                min_price = today_price ;
            }
            int temp = today_price - min_price;
            if (temp > max_price){
                max_price= temp;
            }
        }
        return max_price;
    }

}
