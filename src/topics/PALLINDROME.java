package topics;

public class PALLINDROME {
    static void main(String[] args) {
        System.out.println(is_palindrome("madam"));
    }

    static boolean is_palindrome(String s){
        if (s==null || s.length()==0 ) return  false;
        String rev = "";
        for (int i = s.length() - 1; i >= 0 ; i--) {
            char ch = s.charAt(i);
            rev = rev+ch;
        }
        return s.equals(rev);
    }
}

