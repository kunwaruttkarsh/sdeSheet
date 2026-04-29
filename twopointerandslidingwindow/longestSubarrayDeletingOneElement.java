package twopointerandslidingwindow;

public class longestSubarrayDeletingOneElement {
    public int longestSubarrayDeletingOneElement(int[] nums){

        int l = 0, count = 0, max = 0;

        for(int r = 0; r < nums.length; r++){

            if(nums[r] == 0) count++;

            while(count < 1 && r < l){
                if(nums[l] == 0) count--;
                l++;
            }

            max = Math.max(max, (r-l));
        }

        return max;
    }
}
