class subsetSum {

// recurssive solution to subset sum problem
    boolean subsetSum(int arr[], int n, int sum){
        if(sum==0) return true;
        if(n==0) return false;

        if(arr[n-1] > sum){
            return subsetSum(arr, n-1, sum);

        }else{
            return subsetSum(arr, n-1, sum)  || subsetSum(arr, n-1, sum-arr[n-1]);
        }
    }


    

    // dynamic programming solution to subset sum problem top down approach
    boolean subsetSumDP(int arr[], int n, int sum){
        boolean dp[][] = new boolean[n+1][sum+1];

        for(int i=0; i<=n; i++){
            dp[i][0] = true; // if sum is 0, then we can always have an empty subset
        }
        for(int i=1; i<=sum; i++){
            dp[0][i] = false; // if there are no elements, we cannot have a non-zero sum
        }

        for(int i=1; i<=n; i++){
            for(int j=1; j<=sum; j++){
                if(arr[i-1] > j){
                    dp[i][j] = dp[i-1][j]; // we cannot include the current element
                }else{
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-arr[i-1]]; // we can either include or exclude the current element
                }
            }
        }
        return false;

    }
    




  }
