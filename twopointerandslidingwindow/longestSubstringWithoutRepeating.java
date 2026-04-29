package twopointerandslidingwindow;

import java.util.HashMap;
import java.util.Map;

public class longestSubstringWithoutRepeating {
    
}
// approach 1
//tc = o(n2);
//sc = o(n);
// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//       int n = s.length();
//       int max = 0;
       
//        for(int i = 0; i < n; i++){
//         int len = 0;
//         Set<Character> set = new HashSet<>();
//           for(int j = i; j < n; j++){
//             if(set.contains(s.charAt(j))){
//                 break;
//             }else{
//                 set.add(s.charAt(j));
//                 len++;
//                 if(len > max){
//                     max = len;
//                 }
//             }
//           }
//        }
//        return max;
//     }
// }

//approach 2
// tc = o(n);
// sc = o(n); one by one shrink 


// class Solution {
//     public int lengthOfLongestSubstring(String s) {
//       int n = s.length();
//       int max = 0;
//        Set<Character> set = new HashSet<>();
//        int left = 0;

//        for(int right = 0; right < n; right++){
      
//          while(set.contains(s.charAt(right))){
//              set.remove(s.charAt(left));
//              left++;
//          }
//          set.add(s.charAt(right));
//          max = Math.max(max, right-left+1);
//        }
//        return max;
//     }
// }
//

//approach 3 
// tc = o(n);
// sc = o(n); direct shrink

class Solution {
    public int lengthOfLongestSubstring(String s) {
      int n = s.length();
      int max = 0;
       Map<Character, Integer> map = new HashMap<>();
       int left = 0;

       for(int right = 0; right < n; right++){
        if(map.containsKey(s.charAt(right))){
            int index = map.get(s.charAt(right));
            left = Math.max(left, index+1);
        }

        map.put(s.charAt(right), right);
        max = Math.max(max, right - left + 1);
       }
       
       return max;
    }
}