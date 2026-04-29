package stackandqueue;

import java.util.Arrays;
import java.util.Stack;

public class previousSmallerElement {
    public static int[] pse(int[] nums){
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];

        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && st.peek() >= nums[i]){
                st.pop();
            }
            ans[i] = st.isEmpty() ? -1 : st.peek();

            st.push(nums[i]);
        }
        return ans;
    }

    public static void main(String[] args) {
        int [] nums = {5,7,9,6,4,2,3,0};
        System.out.println(Arrays.toString(nums));
        System.out.println(Arrays.toString(pse(nums)));
       
        }
    
}
