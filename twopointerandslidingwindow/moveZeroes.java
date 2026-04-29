package twopointerandslidingwindow;

public class moveZeroes {
    
}
class Solution {
    public void moveZeroes(int[] nums) {
        if(nums.length == 0) return;

        int left = 0;

        for(int right = 0; right < nums.length; right++){
            if(nums[right] != 0){
              nums[left] = nums[right];
              left++;
            }
        }

        while(left < nums.length){
            nums[left] = 0;
            left++;
        }
    }
}
