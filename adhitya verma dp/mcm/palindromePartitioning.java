package mcm;

public class palindromePartitioning {
    
    public static void main(String[] args) {
        String s = "abcabc";
        int n = s.length();
        palindromePartition(s, 0, n - 1);

        int dp[][] = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                dp[i][j] = -1;
            }
        }
        System.out.println(palindromePartition(s, 0, n - 1, dp));
    }

    // Recursive solution
    
    private static int palindromePartition(String s, int i, int j){
       if(i>=j) return 0;

       if(isPalindrome(s, i, j)) return 0;

       int minCuts = Integer.MAX_VALUE;

       for(int k = i; k < j; k++){
           int count = 1 + palindromePartition(s, i, k) + palindromePartition(s, k + 1, j);
           if(count < minCuts){
               minCuts = count;
           }
        }
        
         return minCuts;
    }

    // Helper function to check if a substring is a palindrome
    private static boolean isPalindrome(String s, int i, int j) {
        while (i < j) {
            if (s.charAt(i) != s.charAt(j)) {
                return false;
            }
            i++;
            j--;
        }
        return true;
    }

    // Memoization solution
    private static int palindromePartition(String s, int i, int j, int[][] dp) {
        if (i >= j) return 0;

        if (isPalindrome(s, i, j)) return 0;

        if (dp[i][j] != -1) return dp[i][j];

        int minCuts = Integer.MAX_VALUE;

        for (int k = i; k < j; k++) {

            //for more optimisation make left and right variable check if left or right is solved before calling function
            /*
             * if(dp[i][k]!=-1){int left = dp[i][k];}else{int left = palindromePartition(s, i, k, dp);}
             * if(dp[k+1][j]!=-1){int right = dp[k+1][j];}else{int right = palindromePartition(s, k + 1, j, dp);}
             */
            int count = 1 + palindromePartition(s, i, k, dp) + palindromePartition(s, k + 1, j, dp);
            if (count < minCuts) {
                minCuts = count;
            }
        }

        return dp[i][j] = minCuts;
    }
}
