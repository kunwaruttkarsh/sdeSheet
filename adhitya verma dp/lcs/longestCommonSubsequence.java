package lcs;

public class longestCommonSubsequence {

   static int lcs(String s1, String s2, int m, int n){
        if(n==0 || m==0) return 0;
        if(s1.charAt(m-1) == s2.charAt(n-1)){
            // If last characters match, include it in the result
            // and recur for the remaining characters
            return 1 + lcs(s1, s2, m-1, n-1);
        } else {
            // If last characters do not match, find the maximum
            // of two possibilities: excluding the last character of either string
            return Math.max(lcs(s1, s2, m, n-1), lcs(s1, s2, m-1, n));
        }
        
    }

    static int lcsTopDown(String s1, String s2, int m, int n){
        int[][] dp = new int[m+1][n+1];
        for(int i = 0; i <= m; i++) {
            for(int j = 0; j <= n; j++) {
                if(i == 0 || j == 0) {
                    dp[i][j] = 0; // Base case: if one string is empty
                } else if(s1.charAt(i-1) == s2.charAt(j-1)) {
                    dp[i][j] = 1 + dp[i-1][j-1]; // Characters match
                } else {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]); // Characters do not match
                }
            }
        }
        
        return dp[m][n];
    }
}