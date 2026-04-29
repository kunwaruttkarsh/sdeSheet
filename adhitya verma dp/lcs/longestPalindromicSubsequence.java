package lcs;

public class longestPalindromicSubsequence {
    // Find the longest palindromic subsequence in a string
    // lps(a) = lcs(a, reverse(a))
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

    static int longestPalindromicSubsequence(String s) {

        // Reverse the string
        if (s == null || s.length() == 0) {
            return 0; // Edge case for empty string
        }
        String reversed = new StringBuilder(s).reverse().toString();

        // Find the longest common subsequence between the string and its reverse
        // This will give us the length of the longest palindromic subsequence
        return lcsTopDown(s, reversed, s.length(), reversed.length());
    }

}
