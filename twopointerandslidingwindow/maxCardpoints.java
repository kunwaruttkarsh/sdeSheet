package twopointerandslidingwindow;

public class maxCardpoints {
    
}
class Solution {
    public int maxScore(int[] cardPoints, int k) { 
       int n = cardPoints.length;
       int sum = 0;
       for(int i = 0; i < k; i++){
        sum += cardPoints[i];
       }
       
       int max = sum;
       int right = n-1;
       for(int i = k-1; i >= 0; i--){
         sum -= cardPoints[i];
         sum += cardPoints[right];

         max = Math.max(max, sum);
         right--;
       } 
        return max;
       
    }
}