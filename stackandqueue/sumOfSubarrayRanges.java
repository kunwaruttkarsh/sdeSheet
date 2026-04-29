package stackandqueue;

import java.util.Stack;

public class sumOfSubarrayRanges {
    
}
class Solution {
    public long subArrayRanges(int[] nums) {
       return maxSubarraySum(nums) - minSubarraySum(nums);
    }


    public long maxSubarraySum(int[] nums){
        int n = nums.length;
        int[] left = prevLargestEle(nums);
        int[] right = nextLargestEle(nums);
        long sum = 0;

        for(int i = 0; i < n; i++){
            int l = i - left[i];
            int r = right[i] - i;

            sum = sum + ((r)*(l)*(long)nums[i]);

        }
        return sum;
    }


    public int[] prevLargestEle(int[] nums){
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];

        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && nums[st.peek()] <= nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
               ans[i] = -1;
            }else{
                ans[i] = st.peek();
            }
            st.push(i);
        }

        return ans;
    }


    public int[] nextLargestEle(int[] nums){
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];

        for(int i = n-1; i >= 0; i--){
            while(!st.isEmpty() && nums[st.peek()] < nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                 ans[i] = n;
            }else{
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;

    }


    public long minSubarraySum(int[] nums){
         int n = nums.length;
        int[] left = prevSmallestEle(nums);
        int[] right = nextSmallestEle(nums);
        long sum = 0;

        for(int i = 0; i < n; i++){
            int l = i - left[i];
            int r = right[i] - i;

            sum = sum + ((r)*(l)*(long)nums[i]);

        }
        return sum;

    }

    public int[] prevSmallestEle(int[] nums){
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];

        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i] = -1;
            }else{
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;
    }


    public int[] nextSmallestEle(int[] nums){
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];

        for(int i = n-1; i >= 0; i--){
            while(!st.isEmpty() && nums[st.peek()] > nums[i]){
                st.pop();
            }
            if(st.isEmpty()){
                ans[i] = n;
            }else{
                ans[i] = st.peek();
            }
            st.push(i);
        }
        return ans;

    }


}
 // int n = nums.length;
        // long sum = 0;

        // for(int i = 0; i < n; i++){
        //     long min = (long)nums[i];
        //     long max = (long)nums[i];

        //     for(int j = i; j < n; j++){
        //         min = (long)Math.min(min, nums[j]);
        //         max = (long)Math.max(max, nums[j]);
        //         long range = (long)(max-min);
        //         sum += range;
        //     }

            
        // }
        // return (int)sum; 