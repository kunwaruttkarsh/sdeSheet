package mcm;

public class mcm {

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 30};
        int n = arr.length;
        System.out.println(mcm(arr, 1, n - 1));

        int dp[][] = new int[n][n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                dp[i][j] = -1;
            }
        }

    }
    
    //recursive solution
    //Time Complexity: O(2^n)
    private static int mcm (int arr[], int i, int j){
        
        if(i>=j) return 0;
        int min = Integer.MAX_VALUE;

        for(int k = i; k < j; k++){
            int count = mcm(arr, i, k) + mcm(arr, k + 1, j) + arr[i - 1] * arr[k] * arr[j];
            if(count < min){
                min = count;
            }
        }
        return min;
    }

    //Memoization solution
    //Time Complexity: O(n^3)
    private static int mcm(int arr[], int i, int j, int dp[][]) {
        if(i >= j) return 0;
        if(dp[i][j] != -1) return dp[i][j];

        int min = Integer.MAX_VALUE;

        for(int k = i; k < j; k++){
            int count = mcm(arr, i, k, dp) + mcm(arr, k + 1, j, dp) + arr[i - 1] * arr[k] * arr[j];
            if(count < min){
                min = count;
            }
        }
        return dp[i][j] = min;
    }
}
