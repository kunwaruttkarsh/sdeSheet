package twopointerandslidingwindow;

public class minimunSizeSubarraySum {
    public int minimunSizeSubarraySum(int[] nums, int target){
        int minLen = (int)1e9;
        int l = 0, r = 0;
        int sum = 0;

        while(r < nums.length){

           sum =+ nums[r];

           while( sum >= target){
            minLen = Math.min(minLen, (r-l+1));
            sum -= nums[l];
            l++;
           }

           r++;
        }
        return minLen == (int)1e9 ? 0 : minLen;
    }
}
