package binarysearch;

public class smallestDivisor {

    
}

class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int low = 1;
        int high = nums[0];
        for(int num : nums){
            high = Math.max(high, num);
        }

        int ans = high;

        while(low<=high){
            int mid = ((high-low)/2)+low;

            int sum = sum(nums, mid);

            if(sum <= threshold){
                ans = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }
        }

        return ans;


    }

    public int sum(int[] nums, int divisor){
        int s = 0;
        for(int num : nums){
            s += Math.ceil((double)num/divisor);
        }
        return s;

    }
}