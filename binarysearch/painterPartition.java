package binarysearch;

public class painterPartition {
    
}
class Solution {
    public int minTime(int[] arr, int k) {
        int low = 0;
        int  high = 0;
        
        for(int time : arr){
            low = Math.max(low, time);
            high += time;
        }
        
        int maxTime = high;
        
        while(low <= high){
            
            int mid = (high+low)/2;
            
            if(canPaint(arr, mid, k)){
                maxTime = Math.min(maxTime, mid);
                high = mid-1;
            }else{
                low = mid + 1;
            }
        }
        return maxTime;
        
    }
    
    boolean canPaint(int[] arr, int time, int k){
        int painters = 1;
        int painterTime = 0;
        
        for(int t : arr){
            if(painterTime + t <= time){
                painterTime += t;
            }else{
                painters++;
                painterTime = t;
            }
        }
        
        return (painters <= k);
    }
}
 