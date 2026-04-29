public class countOfSubsetSum {
    int countSubsetSum(int arr[], int n, int sum){
        // create a 2D array to store the count of subsets
        int dp[][] = new int[n+1][sum+1];

        // if sum is 0, then there is one subset (the empty set)
        for(int i=0; i<=n; i++){
            dp[i][0] = 1;
        }

        // if there are no elements, then there are no subsets
        for(int i=1; i<=sum; i++){
            dp[0][i] = 0;
        }

        // fill the dp array
        for(int i=1; i<=n; i++){
            for(int j=1; j<=sum; j++){
                if(arr[i-1] > j){
                    dp[i][j] = dp[i-1][j]; // we cannot include the current element
                }else{
                    dp[i][j] = dp[i-1][j] + dp[i-1][j-arr[i-1]]; // we can either include or exclude the current element
                }
            }
        }

        return dp[n][sum];                          
    }
}
