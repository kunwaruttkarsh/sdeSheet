package mcm;

public class booleanParenthesis {
    public static void main(String[] args) {
        String s = "T|F&T^F";
        int n = s.length();
        System.out.println(countBooleanParenthesis(s, 0, n - 1, true));
        int dp[][][] = new int[n][n][2];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                dp[i][j][0] = -1; // false
                dp[i][j][1] = -1; // true
            }
        }   
        System.out.println(countBooleanParenthesis(s, 0, n - 1, true, dp));
        
    }
    // Recursive solution
    private static int countBooleanParenthesis(String s, int i, int j, boolean isTrue){
        if(i > j) return 0;
        if(i==j){
            if(isTrue){
                if(s.charAt(i) == 'T') return 1;
                else return 0;
            } else {
                if(s.charAt(i) == 'F') return 1;
                else return 0;
            }
        }

        int count = 0;

            for(int k = i + 1; k < j; k += 2) {
                char operator = s.charAt(k);
                int leftTrue = countBooleanParenthesis(s, i, k - 1, true);
                int leftFalse = countBooleanParenthesis(s, i, k - 1, false);
                int rightTrue = countBooleanParenthesis(s, k + 1, j, true);
                int rightFalse = countBooleanParenthesis(s, k + 1, j, false);
                
                
                if (operator == '&') {
                    if (isTrue) {
                        count += leftTrue * rightTrue;
                    } else {
                        count += leftFalse * rightFalse + leftTrue * rightFalse + leftFalse * rightTrue;
                    }
                } else if (operator == '|') {
                    if (isTrue) {
                        count += leftTrue * rightTrue + leftTrue * rightFalse + leftFalse * rightTrue;
                    } else {
                        count += leftFalse * rightFalse;
                    }
                } else if (operator == '^') {
                    if (isTrue) {
                        count += leftTrue * rightFalse + leftFalse * rightTrue;
                    } else {
                        count += leftTrue * rightTrue + leftFalse * rightFalse;
                    }
                }
            }
            return count;
        }
    // Memoization solution
    private static int countBooleanParenthesis(String s, int i, int j, boolean isTrue, int[][][] dp) {
        if (i > j) return 0;
        if (i == j) {
            if (isTrue) {
                return s.charAt(i) == 'T' ? 1 : 0;
            } else {
                return s.charAt(i) == 'F' ? 1 : 0;
            }
        }

        if (dp[i][j][isTrue ? 1 : 0] != -1) return dp[i][j][isTrue ? 1 : 0];

        int count = 0;

        for (int k = i + 1; k < j; k += 2) {
            char operator = s.charAt(k);
            int leftTrue = countBooleanParenthesis(s, i, k - 1, true, dp);
            int leftFalse = countBooleanParenthesis(s, i, k - 1, false, dp);
            int rightTrue = countBooleanParenthesis(s, k + 1, j, true, dp);
            int rightFalse = countBooleanParenthesis(s, k + 1, j, false, dp);

            if (operator == '&') {
                if (isTrue) {
                    count += leftTrue * rightTrue;
                } else {
                    count += leftFalse * rightFalse + leftTrue * rightFalse + leftFalse * rightTrue;
                }
            } else if (operator == '|') {
                if (isTrue) {
                    count += leftTrue * rightTrue + leftTrue * rightFalse + leftFalse * rightTrue;
                } else {
                    count += leftFalse * rightFalse;
                }
            } else if (operator == '^') {
                if (isTrue) {
                    count += leftTrue * rightFalse + leftFalse * rightTrue;
                } else {
                    count += leftTrue * rightTrue + leftFalse * rightFalse;
                }
            }
        }

        dp[i][j][isTrue ? 1 : 0] = count;
        return count;   

       }
    }

