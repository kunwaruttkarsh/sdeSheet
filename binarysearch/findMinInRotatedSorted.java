package binarysearch;

public class findMinInRotatedSorted {
    
}
class Solution {
    public int findMin(int[] nums) {
        int low = 0;
        int high = nums.length-1;
        int min = Integer.MAX_VALUE;

        while(low <= high){
            int mid = ((high-low)/2) + low;

            if(nums[low] <= nums[mid]){
                min = Math.min(min, nums[low]);
                low = mid+1;
            }

            if(nums[mid] <= nums[high]){
                min = Math.min(min, nums[mid]);
                high = mid-1;
            }
        }
        return min;
    }
}