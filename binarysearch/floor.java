package binarysearch;

public class floor {
    
}
class Solution {
    public int findFloor(int[] arr, int x) {
        int low = 0;
        int high = arr.length-1;
        int lowerBound = -1;
        
        while(low <= high){
            int mid = ((high-low)/2)+low;
            
            if(arr[mid] <= x){
                lowerBound = mid;
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        
        return lowerBound;
        
    }
}
