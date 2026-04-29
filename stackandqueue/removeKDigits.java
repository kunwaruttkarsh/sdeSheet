package stackandqueue;

import java.util.Stack;

public class removeKDigits {
    
}
class Solution {
    public String removeKdigits(String num, int k) {

        if(k == num.length()) return "0";
        Stack<Character> st = new Stack<>();

        for (char c : num.toCharArray()) {
            while (!st.isEmpty() && k > 0 && c < st.peek()) {
                st.pop();
                k--; 
            }
            st.push(c);
        } 

        while (k > 0) {
            st.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();
        while (!st.isEmpty()) {
            sb.append(st.pop());
        }
        sb.reverse();

        int i = 0;
        while (i < sb.length() - 1 && sb.charAt(i) == '0') {
            i++;
        }

        return sb.substring(i);
    }
}