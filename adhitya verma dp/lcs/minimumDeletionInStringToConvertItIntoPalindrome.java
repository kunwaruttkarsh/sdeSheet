package lcs;

public class minimumDeletionInStringToConvertItIntoPalindrome {
    // Minimum number of deletions to convert a string into a palindrome
    // This is equivalent to the length of the string minus the length of its longest palindromic subsequence

    static int minimumDeletionsToPalindrome(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        int lcsLength = longestCommonSubsequence.lcsTopDown(s, reversed, s.length(), reversed.length());
        return s.length() - lcsLength;
    }
}
