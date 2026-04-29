package lcs;

public class longestRepeatingSubsequence {
     static int longestRepeatingSubsequence(String s1,int m ){

        String s2 = s1; // For longest repeating subsequence, we compare the string with itself
        int n = s2.length();
        // Using dynamic programming to find the length of the longest repeating subsequence
        
        int[][] dp = new int[m+1][n+1];
        for(int i = 0; i <= m; i++) {
            for(int j = 0; j <= n; j++) {
                if(i == 0 || j == 0) {
                    dp[i][j] = 0; // Base case: if one string is empty
                    // here if i = j length is not increased 
                } else if(s1.charAt(i-1) == s2.charAt(j-1) && i != j) {
                    dp[i][j] = 1 + dp[i-1][j-1]; // Characters match
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]); // Characters do not match
                }
            }
        }
        
        return dp[m][n];
    }
}
