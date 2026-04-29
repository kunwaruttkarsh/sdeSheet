package twopointerandslidingwindow;

public class kongestRepeatingCharacterReplacment {
    
}
// class Solution {
//     public int characterReplacement(String s, int k) {
//         int maxLen = 0;

//         for(int i = 0; i < s.length(); i++){
//             int[] hash = new int[26];
//             int maxFreq = 0;

//             for(int j = i; j < s.length(); j++){
//                 hash[s.charAt(j) - 'A'] += 1;

//                 maxFreq = Math.max(maxFreq, hash[s.charAt(j) - 'A']);

//                 int changes = (j-i+1) - maxFreq;

//                 if(changes <= k){
//                     maxLen = Math.max(maxLen, (j-i+1));
//                 }else{
//                     break;
//                 }
//             }
//         }
//         return maxLen;
//     }
// }

class Solution {
    public int characterReplacement(String s, int k) {
        int maxLen = 0;
        int maxf = 0;
        int[] hash = new int[26];
        int l = 0;
        int r = 0;

        while(r < s.length()){

            hash[s.charAt(r) - 'A']++;
            maxf = Math.max(maxf, hash[s.charAt(r) - 'A']);

            if((r-l+1) - maxf > k){
                hash[s.charAt(l) - 'A']--;
                l++;
            } 

            if((r-l+1) - maxf <= k){
                maxLen = Math.max(maxLen, (r-l+1));
            } 

            r++;
        }

    
        return maxLen;
    }
}