package twopointerandslidingwindow;

import java.util.Arrays;

public class threeSumClosest {
    
}

class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);

        int n = nums.length;
        int minDiff = Integer.MAX_VALUE;
        int ans = 0;


        for(int i = 0; i < n - 2; i++){

           if(i > 0 &&  nums[i] == nums[i-1]) continue;

           int left = i+1;
           int right = n-1;

           while(left < right){

            int sum = nums[i] + nums[left] + nums[right];
            int diff = Math.abs(sum-target);
            if(diff == 0) return target;

            if(diff < minDiff){
                minDiff = diff;
                ans = sum;
            }

            if(sum < target){
                left++;
            }else if(sum > target){
                right--;
            }else{
                break;
            }

           }
        }

        return ans;
    }
}