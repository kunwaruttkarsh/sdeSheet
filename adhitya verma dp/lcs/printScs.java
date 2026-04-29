package lcs;

public class printScs {
    

     static String printScs(String s1, String s2, int m, int n){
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
        
        // Print the scs
        StringBuilder scs = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                scs.append(s1.charAt(i - 1)); // Append matching character
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                scs.append(s1.charAt(i - 1)); // Append character from s1
                i--; // Move up in the table
            } else {
                scs.append(s2.charAt(j - 1)); // Append character from s2
                j--; // Move left in the table
            }
           
        }   

        // If there are remaining characters in s1 or s2, append them
        while (i > 0) {
            scs.append(s1.charAt(i - 1));
            i--;
        }   
        
        // If there are remaining characters in s2, append them
        while (j > 0) {
            scs.append(s2.charAt(j - 1));
            j--;
        }
        // Since we built the SCS backwards, we need to reverse it
        return scs.reverse().toString();
    }
}
