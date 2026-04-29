class Solution {
    public String shortestPalindrome(String s) {
        if (s == null || s.length() == 0) {
            return s;
        }

        // Reverse the string
        String rev_s = new StringBuilder(s).reverse().toString();

        // Concatenate s, a special character, and rev_s
        String concat = s + "#" + rev_s;

        // Compute the LPS (Longest Prefix Suffix) array
        int[] lps = computeLPSArray(concat);

        // Get the length of the longest prefix which is also suffix
        int longestPrefixLength = lps[lps.length - 1];

        // Characters to be added in front of s to make it a palindrome
        String addOn = rev_s.substring(0, s.length() - longestPrefixLength);

        return addOn + s;
    }

    private int[] computeLPSArray(String s) {
        int n = s.length();
        int[] lps = new int[n];
        int length = 0; // length of the previous longest prefix suffix
        int i = 1;

        lps[0] = 0; // lps[0] is always 0

        // the loop calculates lps[i] for i = 1 to n-1
        while (i < n) {
            if (s.charAt(i) == s.charAt(length)) {
                length++;
                lps[i] = length;
                i++;
            } else { // (s.charAt(i) != s.charAt(length))
                if (length != 0) {
                    length = lps[length - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }
        return lps;
    }
}


