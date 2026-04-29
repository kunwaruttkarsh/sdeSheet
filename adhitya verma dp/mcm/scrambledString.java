import java.util.HashMap;

public class scrambledString {
    // Function to check if two strings are scrambled versions of each other
    public static void main(String[] args) {
        String s1 = "great";
        String s2 = "rgeat";
        
       System.out.println(isScramble(s1, s2));

       HashMap<String, Boolean> memo = new HashMap<>();
       System.out.println(isScrambleMemo(s1, s2, memo));


    }

    //recursive function to check if two strings are scrambled
    private static boolean isScramble(String s1, String s2){
        if(s1.length() != s2.length()) {
            return false;
        }
        if(s1.length() == 0 && s2.length() == 0) {
            return true;
        }
        if(s1.compareTo(s2)==0) {
            return true;
        }
        if(s1.length() <= 1) {
            return false;
        }

        int n = s1.length();
        boolean flag = false;

        for(int i=1; i<=n-1; i++){
            //condition 1 if swapped condition 2 if not swapped
            //s1[0...i-1] and s2[n-i...n-1] are swapped
            //s1[i...n-1] and s2[0...n-i-1] are not swapped
            if((isScramble(s1.substring(0, i), s2.substring(n-i, n)) && isScramble(s1.substring(i, n), s2.substring(0, n-i))) ||
               (isScramble(s1.substring(0, i), s2.substring(0, i)) && isScramble(s1.substring(i, n), s2.substring(i, n)))) {
                flag = true;
                break;
            }
        }
        return flag;

    }

    //memoization function to check if two strings are scrambled
    private static boolean isScrambleMemo(String s1, String s2, HashMap<String, Boolean> memo) {
        String key = s1 + " " + s2;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        if (s1.length() != s2.length()) {
            return false;
        }
        if (s1.length() == 0 && s2.length() == 0) {
            return true;
        }
        if (s1.compareTo(s2) == 0) {
            return true;
        }
        if (s1.length() <= 1) {
            return false;
        }

        int n = s1.length();
        boolean flag = false;

        for (int i = 1; i <= n - 1; i++) {
            // condition 1 if swapped condition 2 if not swapped
            // s1[0...i-1] and s2[n-i...n-1] are swapped
            // s1[i...n-1] and s2[0...n-i-1] are not swapped
            if ((isScrambleMemo(s1.substring(0, i), s2.substring(n - i, n), memo) &&
                 isScrambleMemo(s1.substring(i, n), s2.substring(0, n - i), memo)) ||
                (isScrambleMemo(s1.substring(0, i), s2.substring(0, i), memo) &&
                 isScrambleMemo(s1.substring(i, n), s2.substring(i, n), memo))) {
                flag = true;
                break;
            }
        }

        memo.put(key, flag);
        return flag;
    }
    
}
