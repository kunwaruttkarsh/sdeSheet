package lcs;

public class minimumNoOfInsertionOrDeletion {

    //minimum number of insertion and deletion to convert s1 to s2
    // deltion = length of s1 - lcs(s1, s2)
    // insertion = length of s2 - lcs(s1, s2)

    static int minimumNoOfInsertionOrDeletion(String s1, String s2) {
        int m = s1.length();
        int n = s2.length();
        int[][] dp = new int[m + 1][n + 1];

        // Fill the dp array using LCS logic
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0; // Base case: if one string is empty
                } else if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1]; // Characters match
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]); // Characters do not match
                }
            }
        }

        // Calculate the number of deletions and insertions
        int lcsLength = dp[m][n];
        int deletions = m - lcsLength;
        int insertions = n - lcsLength;

        return deletions + insertions;
    }
}