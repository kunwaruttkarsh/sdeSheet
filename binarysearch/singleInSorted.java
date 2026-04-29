package binarysearch;

public class singleInSorted {
    
}

//use odd even index 

class Solution {
    public int singleNonDuplicate(int[] nums) {
        int low  = 0;
        int high = nums.length-1;
        if(nums.length == 1) return nums[low];
        
        while(low <= high){
            int mid = ((high-low)/2) + low;

            if(mid == 0){
                if(nums[mid] != nums[mid+1]){
                    return nums[mid];
                }

            }else if(mid == nums.length-1){
                if(nums[mid] != nums[mid-1]){
                    return nums[mid];
                }

            }else if(nums[mid] != nums[mid - 1] && nums[mid] != nums[mid+1]){
                return nums[mid];

            }else if(mid % 2 == 0){
                if(nums[mid] == nums[mid-1]){
                    high = mid-1;
                }else{
                    low = mid+1;
                }

            }else if(mid % 2 == 1){
                if(nums[mid] == nums[mid+1]){
                    high = mid-1;
                }else{
                    low = mid+1;
                }

            } 
        }

        return -1;
    }
}