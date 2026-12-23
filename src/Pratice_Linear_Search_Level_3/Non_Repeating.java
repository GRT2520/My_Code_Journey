package Pratice_Linear_Search_Level_3;

import java.util.HashMap;

public class Non_Repeating {
    static void main(String[] args) {
        String str = "swiss";
        System.out.println(execcution(str));
    }
    static char execcution (String str){
        HashMap<Character, Integer> map = new HashMap<>();
        for (char ch : str.toCharArray()){
           int current_count = map.getOrDefault(ch ,0);
           map.put(ch , current_count+1);
        }
        for(char ch1 :str.toCharArray()){
            int count = map.get(ch1);
            if(count==1){

                return ch1;
            }

        }
return ' ';
    }
}
