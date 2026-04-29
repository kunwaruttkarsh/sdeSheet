package binarysearch;

public class searchIn2D {
    
}
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;

        int size = n*m;

        int low = 0;
        int high = size-1;

        while(low <= high){
            int mid = ((high-low)/2)+low;

            int row = mid/m;
            int col = mid%m;

            if(target == matrix[row][col]){
                return true;
            }else if(target > matrix[row][col]){
                 low = mid+1;
            }else{
                high = mid-1;
            }
        }

        return false;
    }
}