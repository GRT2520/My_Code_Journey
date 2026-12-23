package Linear_Search;

public class Even_digit {
    static void main(String[] args) {
        int [] nums = {12,345,2,6,7896};
        System.out.println(findNumbers(nums));
        System.out.println(digits(-34545252));
    }

    static int findNumbers(int[] nums){
        int count =0;
        for(int num : nums){
            if (even(num)){
                count++;
            }
        }
        return count;
    }

//    functions to check whether a number contains even digits or not
    static boolean even(int num){
        int number_of_digits = digits(num);
       return number_of_digits % 2 == 0;   //shortcut
        /*
        if (number_of_digits % 2 ==0){
            return true;
        }
        return false;
         */
    }

//    count number of digits in a number
    static int digits(int num){
        if (num<0){
            num = num * -1;  /// convert negative number to positive
        }
        if (num ==0){
            return 1;
        }
        int count = 0;
        while (num>0){
            count ++;
            num = num/10;  //num/=10
        }
        return count;
    }
}
