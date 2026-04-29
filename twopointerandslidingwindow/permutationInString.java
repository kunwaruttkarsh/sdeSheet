package twopointerandslidingwindow;

public class permutationInString {
    
}
class Solution {
    public boolean checkInclusion(String s1, String s2) {
       int[] map = new int[26];
       for(char c : s1.toCharArray()){
        map[c - 'a']++;
       } 

       int l = 0, r = 0, count = 0;
       
       while(r < s2.length()){
        if(map[s2.charAt(r) - 'a'] > 0) count++;
        map[s2.charAt(r) - 'a']--;
        
        if((r-l+1) > s1.length()){
        
        map[s2.charAt(l) - 'a']++;
        if(map[s2.charAt(l) - 'a'] > 0) count--;
        l++;
        }

        if(count == s1.length() && count == r-l+1){
           return true;
        }
        r++;


       }
       return false;
    }
} 