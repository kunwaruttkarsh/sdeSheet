package stackandqueue;

import java.util.ArrayDeque;
import java.util.Deque;

public class slidingWindowMax {
    
}
// class Solution {
//     public int[] maxSlidingWindow(int[] nums, int k) {
//         int n = nums.length;
//         int[] ans = new int [n-k+1];
//         int index = 0;

//         for(int i = 0; i <= n-k; i++){
//             int maxi = nums[i];
//             for(int j = i; j <= i+k-1; j++){
//                 maxi = Math.max(maxi, nums[j]);
//             }
//             ans[index++] = maxi;
//         }
//         return ans;
//     }
// }



class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] ans = new int [n-k+1];
        int index = 0;
        
        // use of double ended queue to maintain asc monotonic stack

        Deque<Integer> dq = new ArrayDeque<>();

        for(int i = 0; i < n; i++){

            // if sixe exeeds window
            if(!dq.isEmpty() && dq.peekFirst() < i-k+1){
                dq.pollFirst();
            }

            // if stack elements are smaller 
            while(!dq.isEmpty() && nums[dq.peekLast()] < nums[i]){
                dq.pollLast();
            }

            dq.addLast(i);

            // if window is valid 
            if(i >= k-1){
                ans[index++] = nums[dq.peekFirst()];
            }


        }
        
        return ans;
    }
}