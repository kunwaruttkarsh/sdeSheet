public class coinChange {
    // This code is a solution to the Coin Change problem using dynamic programming.
    // The problem is to find the number of ways to make a certain amount of money using a given set of coin denominations.
}
class Solution {
    public int change(int amount, int[] coins) {

     
        int n = coins.length;
        if(n==0) return 0;
        int dp[][] = new int[n+1][amount+1];


        for(int i = 0; i<=amount; i++){
            dp[0][i] = 0;
        }

        for(int i = 0; i<=n; i++){
            dp[i][0] = 1;

        }

        for(int i=1; i<=n; i++){
            for(int j=1; j<=amount; j++){
                if(coins[i-1]>j){
                    dp[i][j] = dp[i-1][j];
                }else{
                    dp[i][j] = dp[i-1][j] + dp[i][j-coins[i-1]]; // be attentive in this line 

                }
            }
        }
        return dp[n][amount];
    }
}