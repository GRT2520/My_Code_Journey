package BINARY_SEARCH_QUESTION.TWO_D_Arraayys;

import java.util.Arrays;

public class Sorted_Matrix {
    static void main(String[] args) {
        int [] [] arr = {{1,2,3},
                {4,5,6},{7,8,9}};
        System.out.println(Arrays.toString(search(arr,6)));
    }

    // search in the row provided between the columns provided
    static int[] binary(int[][] matrix , int row , int col_start ,int col_end , int target ){
        while (col_start <= col_end){
            int mid = col_start + (col_end - col_start)/2;
            if (matrix[row][mid] == target) return new int[] {row,mid};
            if (matrix[row][mid] < target){
                col_start = mid+1;
            }
            else {
                col_end = mid-1;
            }
        }
        return new int[]{-1,-1};
    }

    static int [] search(int[][] matrix , int target) {
        int rows = matrix.length;
        ;
        int columns = matrix[0].length; // be cautious matrix may be empty

        if (rows == 1) {
            return binary(matrix, 0, 0, columns - 1, target);
        }
        int row_start = 0;
        int row_end = rows - 1;
        int col_mid = columns / 2;
        // run the loop till 2 rows are remaining
        while (row_start < (row_end - 1)) {
            // while this is true it will have more than 2 rows which we have to eliminate
            int mid = row_start + (row_end - row_start) / 2;
            if (matrix[mid][col_mid] == target) {
                return new int[]{mid, col_mid};
            }
            if (matrix[mid][col_mid] < target) {
                row_start = mid;
            } else {
                row_end = mid;
            }
        }

        // now we have 2 rows
        //check whethere the target is in the column of 2 rows
        if (matrix[row_start][col_mid] == target) {
            return new int[]{row_start, col_mid};
        }

        if (matrix[row_start + 1 ][col_mid] == target) {
            return new int[]{row_start + 1, col_mid};
        }

        //search in 1st half or
        if (target <= matrix[row_start][col_mid-1]){
          return binary(matrix, row_start , 0,col_mid-1 ,target);
        }
        //in 2nd half
        if (target >= matrix[row_start][col_mid +1] && target <= matrix[row_start][columns-1]){
          return binary(matrix,row_start,col_mid+1 , columns-1 , target);
        }
        //or in 3rd half
        if (target <= matrix[row_start+1][col_mid-1]){
            return binary(matrix,row_start+1,0 , col_mid+1 , target);
        }
       else {
            return binary(matrix,row_start,col_mid+1 , columns-1 , target);
        }

    }
}
