package binarysearch;

public class findPeakIn2D {
    
}
class Solution {
    public int[] findPeakGrid(int[][] mat) {
      int n = mat.length;
      int m = mat[0].length;

      int low = 0;
      int high = m-1;

      while(low <= high){

        int col = ((high-low)/2)+low;
        
        int row = 0;
        for(int i = 0; i < n; i++){
           if(mat[row][col] < mat[i][col]){
            row = i;
           }
        }

        int left = ((col-1) >= 0) ? mat[row][col-1] : -1;
        int right = ((col+1) < m) ? mat[row][col+1] : -1;

        if(left < mat[row][col] && right < mat[row][col]){
            return new int[]{row, col};
        }else if(left > mat[row][col]){
            high = col-1;
        }else{
            low = col+1;
        }

      }

      return new int[]{-1,-1};
    }
}