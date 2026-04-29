public class equalSumPartition {
    
    public static void main(String[] args) {
        int[] nums = {1, 5, 11, 5};
        System.out.println("Can the array be partitioned into two subsets with equal sum? " + canPartition(nums));
    }


    public static boolean canPartition(int[] nums) {
      int sum = 0;
      int n = nums.length;

      for(int num : nums){
        sum += num;
      }

      if(sum%2 == 1) return false;
      
      sum = sum/2;

      boolean dp[][] = new boolean[n+1][sum+1];
      
      for(int i = 0; i<=n; i++){
        dp[i][0] = true;
      }

      for(int i = 0; i<=sum; i++){
        dp[0][i] = false;
      }

       for(int i=1; i<=n; i++){
            for(int j=1; j<=sum; j++){
                if(nums[i-1] > j){
                    dp[i][j] = dp[i-1][j]; // we cannot include the current element
                }else{
                    dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i-1]]; // we can either include or exclude the current element
                }
            }
        }

        return dp[n][sum];
      }

    }
