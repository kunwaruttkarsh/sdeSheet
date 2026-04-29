package binarysearch;

public class rotatedSorted2 {
    
}
class Solution {
    public boolean search(int[] nums, int target) {
         int low = 0;
        int high = nums.length-1;

        while(low <= high){
            int mid = ((high-low)/2)+low;

            if(nums[mid] == target){
                return true;
            }

            //ambiguity
            if (nums[low] == nums[mid] && nums[mid] == nums[high]) {
             low++;
             high--;
             continue;
            }   
            
            //if left half is sorted 
            if(nums[low] <= nums[mid]){
                if(nums[mid] > target && nums[low] <= target){
                    high = mid-1;
                }else{
                    low = mid+1;
                }
            }else{
            //if right sorted
                if(nums[mid] < target && target <= nums[high]){
                    low = mid+1;
                }else{
                    high = mid-1;
                }
            }
        }
        return false;
    }
}