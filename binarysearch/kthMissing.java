package binarysearch;

public class kthMissing {
    
}
class Solution {
    public int findKthPositive(int[] arr, int k) {
        int low = 0;
        int high = arr.length - 1;

        while(low <= high){
            int mid = ((high-low)/2)+low;

            int missing = arr[mid] - (mid + 1);

            if(missing < k){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }

        return high + k + 1;
    }
}