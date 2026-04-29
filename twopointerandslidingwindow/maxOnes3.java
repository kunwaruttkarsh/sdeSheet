package twopointerandslidingwindow;

public class maxOnes3 {
    
}
class Solution {
    public int longestOnes(int[] nums, int k) {
      
      int n = nums.length;
      int maxLen = 0;
      int left = 0;

      int countZeroes = 0;

      for(int right = 0; right < n; right++){
        if(nums[right] == 0){
          countZeroes++;
        }

        while(countZeroes > k){
            if(nums[left] == 0) countZeroes--;
            left++;
        }
        maxLen = Math.max(maxLen, right - left +1);

      }
      return maxLen;
        
    }
}