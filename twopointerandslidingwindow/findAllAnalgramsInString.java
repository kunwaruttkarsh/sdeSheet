package twopointerandslidingwindow;

import java.util.ArrayList;
import java.util.List;

public class findAllAnalgramsInString {
    
}
class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int[] hash = new int[26];

        for(char c : p.toCharArray()){
            hash[c - 'a']++;
        }

        int l = 0, r = 0;
        int count = 0;

        while(r < s.length()){
            if(hash[s.charAt(r) - 'a'] > 0) count++;
            hash[s.charAt(r) - 'a']--;

            if((r-l+1) > p.length()){
        
             hash[s.charAt(l) - 'a']++;
             if(hash[s.charAt(l) - 'a'] > 0) count--;
            l++;
            }
 
            if(count == p.length()){
                ans.add(l);
            }
            r++;
        }
        return ans;
    }
}