package binarysearch;

public class boquets {
    
}
class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        if((long)m*k > bloomDay.length) return -1;
        
        int low = 1;
        int high = bloomDay[0];

        for(int day : bloomDay){
            high = Math.max(high, day);
        }
        
        int ans = high;

        while(low <= high){
          int mid = ((high-low)/2)+low;

          if(possible(bloomDay, m, k, mid)){
            ans = mid;
            high = mid-1;
          }else{
            low = mid+1;
          }
        }

        return ans;
        
    }
    public boolean possible(int[] bloomDay, int m, int k, int day){
        int count = 0; 
        int boq = 0;

        for(int i : bloomDay){
            if(i <= day){
                count++;

            if(count == k){
                count = 0;
                boq++;
            }

            }else{
                count = 0;
            }

        }

        return boq >= m;
    }
}