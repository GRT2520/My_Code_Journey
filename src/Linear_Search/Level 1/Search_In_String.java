package Linear_Search;

import java.util.Arrays;

public class Search_In_String {
    static void main(String[] args) {
      String name = "gyan";
      char target ='n';
        System.out.println(search(name,target));  //It will give value of boolean --> true / false
        System.out.println(Arrays.toString(name.toCharArray()));  //?
    }

    static boolean search2(String str , char target){
        if(str.length() == 0){
            return false;
        }

        for (char ch : str.toCharArray()){  //this is for-each loop
            if (ch == target){
                return true;
            }
        }
        return false;
    }

    static boolean search(String str , char target){
      if(str.length() == 0){
          return false;
      }
        for (int i = 0; i <str.length() ; i++) {
          if (target == str.charAt(i)){   // in string we have to use charAt(i) to check value of string in linear search
              return true;
          }
        }
        return false ;
    }

}
