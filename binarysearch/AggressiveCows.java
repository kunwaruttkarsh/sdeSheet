package binarysearch;

import java.util.Arrays;

public class AggressiveCows {
    
}
class Solution {
    public int aggressiveCows(int[] stalls, int k) {
      Arrays.sort(stalls);
      
      int low = 1;
      int high = stalls[stalls.length-1] - stalls[0];
      
      int ans = 0;
      
      while(low <= high){

        int mid = (low + high) / 2;
        
        if(canPlace(stalls, k, mid)) {
            ans = mid;       
            low = mid + 1;   
        } else {
            high = mid - 1; 
        }   

      }
      return ans;
        
    }
    
    //feasiblity function to check if cows can be placed or or the current distance 
    
    boolean canPlace(int[] stalls, int cows, int dist) {
      int count = 1;
      int last = stalls[0];

      for(int i = 1; i < stalls.length; i++) {
         if(stalls[i] - last >= dist) {
            count++;
            last = stalls[i];
         }

         if(count >= cows) return true;
       }

       
    return false;
    }
    
    
}