package Linear_Search;

public class Problem_1 {
     static void main(String[] args) {
        int[] num = {23, 45, 1, 2, 8, 19, -3, 16, -11, 28};
        int target = 1;
        int ans = linaer_search(num, target);
        System.out.println(ans);
    }

    // search the target & return true or false
    static boolean linaer_search3(int[] arr, int target) {
        if (arr.length == 0) {
            return false;
        }
        for (int element : arr) {
            if (element == target) {
                return true;   // fixed
            }
        }
        return false;
    }

    // search the target & return the element
    static int linaer_search2(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        for (int element : arr) {
            if (element == target) {
                return element;
            }
        }
        return -1;
    }

    // Search in the array : return the index if found otherwise return -1
    static int linaer_search(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        for (int index = 0; index < arr.length; index++) {
            int element = arr[index];
            if (element == target) {
                return index;
            }
        }
        return -1;
    }
}