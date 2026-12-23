package Linear_Search;

public class Richest_Customer_Wealth {
    static void main(String[] args) {
        int[][] accounts = {{1, 2, 3}, {3, 2, 1}};

        Richest_Customer_Wealth obj = new Richest_Customer_Wealth();
        int result = obj.maximumWealth(accounts);

        System.out.println("Richest customer wealth: " + result);
    }

    public int maximumWealth(int[][] accounts) {
//        person = rol   &&&    accounts = column
        int ans =Integer.MIN_VALUE;
        for (int person = 0; person < accounts.length ; person++) {
//            when u start a new col , take a new sum of that row
            int sum =0;
            for (int account = 0; account < accounts[person].length ; account++) {
              sum += accounts[person][account];
            }

///     Now we have sum of accounts of a person
        /// Check with overall answer

        if (sum > ans){
         ans = sum;
        }

        }
        return ans;
    }

}
/*
Leetcode question number 1672

Input: accounts = [[1,2,3],[3,2,1]]
Output: 6
Explanation:
1st customer has wealth = 1 + 2 + 3 = 6
2nd customer has wealth = 3 + 2 + 1 = 6
Both customers are considered the richest with a wealth of 6 each, so return 6
 */