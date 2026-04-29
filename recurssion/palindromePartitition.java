import java.util.*;
import java.util.ArrayList;
public class palindromePartitition {
    
}
class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        helper(s, 0, new ArrayList<>(), ans);
        return ans;
    }

    private void helper(String s, int index, List<String> substrings, List<List<String>> ans){
        if(index == s.length()){
            ans.add(new ArrayList<>(substrings));
            return;
        }

        for(int i = index; i < s.length(); i++){

            String part = s.substring(index, i+1);

            if(isPalindrome(part)){
                substrings.add(new String(part));
                helper(s, i+1, substrings, ans);
                substrings.remove(substrings.size()-1);
            }
        }
    }

    private boolean isPalindrome(String s){
        int r = s.length()-1;
        int l = 0;

        while(l <= r){
            if(s.charAt(l) != s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }

}