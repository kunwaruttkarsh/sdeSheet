package binarysearch;

public class searchRange {
    
}
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int lb = lowerBound(nums,target);
        int ub = upperBound(nums,target);

        if(lb == -1 || nums[lb] != target){
            return new int[]{-1,-1};
        }

        if(lb == ub) return new int[]{lb,ub};

        return new int[]{lb, ub-1};
     }

    
    int lowerBound(int[] nums, int target){
        int low = 0;
        int high = nums.length-1;
        int lb = -1;

        while(low <= high){
            int mid = ((high-low)/2)+low;

            if(nums[mid] >= target){
                lb = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return lb;
    }
    int upperBound(int[] nums, int target){
        int low = 0;
        int high = nums.length-1;
        int ub = nums.length;

        while(low <= high){
            int mid = ((high-low)/2)+low;

            if(nums[mid] > target){
                ub = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }
        return ub;
    }
}