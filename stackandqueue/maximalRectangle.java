package stackandqueue;

public class maximalRectangle {
    
}
class Solution {
    public int maximalRectangle(char[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        int[][] prefix = new int[n][m];

        int max = 0;

        for(int j = 0; j < m; j++){
            int sum = 0;
            for(int i = 0; i < n; i++){
               if(matrix[i][j] == '1'){
                sum += 1;
               }else{
                sum = 0;
               }
               prefix[i][j] = sum;
            }
        }

        for(int[] nums : prefix){
            max = Math.max(max, maxHistogram(nums));
        }
        
        return max;
    }



    public int maxHistogram(int[] nums){
        int n = nums.length;
        Stack<Integer> st = new Stack<>();
        int max = 0;

        for(int i = 0; i < n; i++){
            while(!st.isEmpty() && nums[st.peek()] >= nums[i]){
                int element = nums[st.peek()];
                st.pop();
                int nse = i;
                int pse = st.isEmpty() ? -1 : st.peek();

                max = Math.max(max, element*(nse - pse - 1));
            }
            st.push(i);
        }

        while(!st.isEmpty()){
                int element = nums[st.peek()];
                st.pop();
                int nse = n;
                int pse = st.isEmpty() ? -1 : st.peek();

                max = Math.max(max, element*(nse - pse - 1));
            }

        return max;
    }
}