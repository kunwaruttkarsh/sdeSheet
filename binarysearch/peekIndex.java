package binarysearch;

public class peekIndex {
    
}
class Solution {
    public int peakIndexInMountainArray(int[] nums) {
        int l = 1;
        int n = nums.length;
        if(n == 1) return 0;
        if(nums[0] > nums[1]) return 0;
        if(nums[n-1] > nums[n-2]) return n-1;
        int r = n-1;
        while(l <= r ){
            int mid = ((r-l)/2)+l;

            if(nums[mid-1] < nums[mid] && nums[mid+1] < nums[mid]){
                return mid;
            }else if(nums[mid+1] < nums[mid]){
                r = mid-1;
            }else{
                l = mid+1;
            }
        }
        return -1;
    }
}