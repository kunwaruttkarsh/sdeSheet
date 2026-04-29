package twopointerandslidingwindow;

public class countNiceSubarrays {
    
}

// use trick two pointer approach for atmost k sum and see odd even as 1 and 0 now subarrays with sum k is equal to subarrays with atmost k sum - subarrays with atmost k-1 sum
class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        return func(nums, k) - func(nums, k-1);

    }

    public int func(int[] nums, int k){

        if(k < 0) return 0;

        int l = 0, r = 0, count = 0, sum = 0;

        while(r < nums.length){
             
             sum = sum + ((nums[r])%2);     //0 for even and 1 for odd

             while(sum > k){
                sum = sum - (nums[l]%2);
                l++;
             }

             count += (r-l+1);
        }

        return count;
    }
}