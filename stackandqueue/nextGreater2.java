package stackandqueue;

import java.util.Stack;

public class nextGreater2 {
    
}
class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        if(n==1) return new int[]{-1};
        int[] nge = new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i = (2*n)-1; i >= 0; i--){
            
            while(!st.isEmpty() && st.peek() <= nums[i%n]){
                st.pop();
            }

            if(i<n){
                if(st.isEmpty()){
                   nge[i] = -1;
                }else{
                    nge[i] = st.peek();
                }
            }

            st.push(nums[i%n]);
                
        }

        return nge;
    }
}

 // for(int i = 0; i < n; i++){
        //     for(int j = i + 1; j < i + n; j++){
        //         int idx = j%n;
        //         if(nums[idx] > nums[i]){
        //             nge[i] = nums[idx];
        //             break;
        //         }
        //         nge[i] = -1;
        //     }

        // }