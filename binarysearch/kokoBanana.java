package binarysearch;

public class kokoBanana {
    
}
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
      int max = piles[0];
      for(int pile : piles){
        max = Math.max(max, pile);
      }

      int low = 1;
      int high = max;
      int ans = max;

      while(low <= high){
        
        int mid = ((high-low)/2) + low;

        int time = reqTime(piles, mid);

        if(time <= h){
            ans = mid;
            high = mid-1;
        }else{
            low = mid+1;
        }
      }

      return ans;

    }
    public int reqTime(int[] piles, int k){
        int req = 0;
        for(int pile : piles){
            req += Math.ceil((double)pile/k);
        }
        return req;
    }
}