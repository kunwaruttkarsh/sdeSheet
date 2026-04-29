package stackandqueue;

public class sumOfSubarraysMinimun {
    
}
// class Solution {
//     public int sumSubarrayMins(int[] arr) {
//         int n = arr.length;
//         int sum = 0;
//         int mod = (int)(1e9 + 7);
//         for(int i = 0; i < n; i++){
//             int min = arr[i];
//             for(int j = i; j < n; j++){
//                 min = Math.min(min, arr[j]);
//                 sum = (sum + min) % mod;
//             }
//         }
//         return sum;
//     }
// }
class Solution {
    public int sumSubarrayMins(int[] nums) {
        int n = nums.length;
        int[] left = pse(nums);
        int[] right = nse(nums);

        long sum = 0;
        int mod = (int)(1e9+7);

        for(int i = 0; i < n; i++){
            long leftCount = i - left[i];
            long rightCount = right[i] - i;

            sum = (sum + (leftCount * rightCount % mod) * nums[i] % mod) % mod;
        }

        return (int)sum;
    }

    public int[] nse(int[] nums){
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];

        for(int i = n-1; i >= 0; i--){
            while(!st.isEmpty() && nums[st.peek()] > nums[i]){
                st.pop();
            }
            ans[i] = st.isEmpty() ? n : st.peek();
            st.push(i);
        }
        return ans;
    }

    public int[] pse(int[] nums){
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];

        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
                st.pop();
            }
            ans[i] = st.isEmpty() ? -1 : st.peek();
            st.push(i);
        }
        return ans;
    }
}