

public class eggDrop {
    public static void main(String[] args) {
        int eggs = 2;
        int floors = 10;
        
        System.out.println("Minimum number of attempts in worst case: " + eggDrop(eggs, floors));
        // You can also implement memoization here if needed
        int dp[][] = new int[eggs + 1][floors + 1];
        for (int i = 0; i <= eggs; i++) {
            for (int j = 0; j <= floors; j++) {
                dp[i][j] = -1; // Initialize DP table
            }
        }
        System.out.println("Minimum number of attempts in worst case with memoization: " + eggDropMemo(eggs, floors, dp));
    }

    private static int eggDrop(int eggs, int floors){
        if(eggs <= 0 || floors < 0) {
            return 0;
        }
        if(floors == 0 || floors == 1) {
            return floors;
        }
        if(eggs == 1) {
            return floors;
        }
        int minAttempts = Integer.MAX_VALUE;
        for(int i = 1; i <= floors; i++) {
            // Drop an egg from the ith floor
            int breakCase = eggDrop(eggs - 1, i - 1); // Egg breaks
            int notBreakCase = eggDrop(eggs, floors - i); // Egg does not break
            
            // Take the maximum of both cases and add 1 for the current attempt
            int worstCaseAttempts = Math.max(breakCase, notBreakCase) + 1;
            
            // Update minimum attempts
            minAttempts = Math.min(minAttempts, worstCaseAttempts);
        }
        return minAttempts;
    }

    private static int eggDropMemo(int eggs, int floors, int[][] dp) {
        if (eggs <= 0 || floors < 0) {
            return 0;
        }
        if (floors == 0 || floors == 1) {
            return floors;
        }
        if (eggs == 1) {
            return floors;
        }
        if (dp[eggs][floors] != -1) {
            return dp[eggs][floors];
        }

        int minAttempts = Integer.MAX_VALUE;
        for (int i = 1; i <= floors; i++) {
            // Drop an egg from the ith floor
            int breakCase = eggDropMemo(eggs - 1, i - 1, dp); // Egg breaks
            int notBreakCase = eggDropMemo(eggs, floors - i, dp); // Egg does not break
            
            // Take the maximum of both cases and add 1 for the current attempt
            int worstCaseAttempts = Math.max(breakCase, notBreakCase) + 1;
            
            // Update minimum attempts
            minAttempts = Math.min(minAttempts, worstCaseAttempts);
        }
        dp[eggs][floors] = minAttempts; // Store result in DP table
        return minAttempts;

}
