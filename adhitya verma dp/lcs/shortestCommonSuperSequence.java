package lcs;

public class shortestCommonSuperSequence {
    //find longest common subsequence and then use it to find shortest common super sequence
     static int shortestCommonSuperSequence(String s1, String s2, int m, int n){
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
        // The length of the shortest common supersequence is the sum of the lengths of both strings minus the length of their longest common subsequence
        // which is stored in dp[m][n]
        return m+n-dp[m][n];
    }
}
