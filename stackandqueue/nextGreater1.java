package stackandqueue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.Stack;

public class nextGreater1 {
     
}


class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        int n = nums2.length;
        int[] ans = new int[nums1.length];
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = n-1; i >=0; i--){
            while(!st.isEmpty() && st.peek() <= nums2[i]){
                st.pop();
            }

            if(st.isEmpty()){
                map.put(nums2[i],-1);
            }else{
                map.put(nums2[i], st.peek());
            }
            st.push(nums2[i]);
        }

        
        for(int i = 0; i < nums1.length; i++ ){
            ans[i] = map.getOrDefault(nums1[i],-1);
        }
        return ans;
    }
}