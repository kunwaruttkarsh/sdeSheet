package stackandqueue;

import java.util.Stack;

public class histogram {
    
}

// class Solution {
//     public int largestRectangleArea(int[] heights) {
//         int n = heights.length;
//         int[] nse = nse(heights);
//         int[] pse = pse(heights);

//         int max = 0; 

//         for(int i = 0; i < n; i++){
//             max = Math.max(max, heights[i] * (nse[i] - pse[i] - 1));
//         }
//         return max;
    
//     }

//     public int[] nse(int[] nums){
//         int n = nums.length;
//         Stack <Integer> st = new Stack<>();
//         int[] ans = new int[n];

//         for(int i = n-1; i >= 0; i--){
//             while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
//                 st.pop();
//             }

//             ans[i] = st.isEmpty() ? n : st.peek();

//             st.push(i);
//         }

//         return ans;
//     }

//     public int[] pse(int[] nums){
//         int n = nums.length;
//         Stack<Integer> st = new Stack<>();
//         int[] ans = new int[n];

//         for(int i = 0; i < n; i++){
//             while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
//                 st.pop();
//             }

//             ans[i] = st.isEmpty() ? -1 : st.peek();

//             st.push(i);
//         }

//         return ans;
//     }
// } 

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        Stack<Integer> st = new Stack<>();
        int maxArea = 0;

        for(int i = 0; i < n; i++){
            while(!st.empty() && heights[st.peek()] >= heights[i]){
                int element = heights[st.peek()];
                st.pop();
                int nse = i;
                int pse = st.isEmpty() ? -1 : st.peek();

                maxArea = Math.max(maxArea, element*(nse - pse -1));
            }
            st.push(i);
        }

        while(!st.isEmpty()){
            int nse = n;
            int element = heights[st.peek()];
            st.pop();
            
            int pse = st.isEmpty() ? -1 : st.peek();

            maxArea = Math.max(maxArea, element*(nse - pse -1));
        }

        return maxArea;
    }
} 