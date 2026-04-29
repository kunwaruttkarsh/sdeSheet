import java.util.ArrayList;

public class countSubsetWithDiff {
  int countDiffSubsetSumsubsetSumDP(int arr[], int n, int sum, int diff){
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
        ArrayList<Integer> subsetSums = new ArrayList<>();
        // if last row true, then we can have a subset with sum j
        for(int j=0; j<=sum; j++){
            if(dp[n][j]){
                subsetSums.add(j);
            }
        }  

        int count = 0;
        for(int i=0; i<subsetSums.size(); i++){
            int subsetSum = subsetSums.get(i);
            // check if the difference is equal to the required difference
            if(Math.abs(subsetSum - (sum - subsetSum)) == diff){
                count++;
            }
        }
        return count;
    }
}
