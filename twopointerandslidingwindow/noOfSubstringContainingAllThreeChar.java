package twopointerandslidingwindow;

import java.util.Arrays;

public class noOfSubstringContainingAllThreeChar {
    
}
// class Solution {
//     public int numberOfSubstrings(String s) {
//         int count = 0;

//         for(int i = 0; i < s.length(); i++){
//             int[] map = new int[3];
//             for(int j = i; j < s.length(); j++){
//                 map[s.charAt(j) - 'a'] = 1;

//                 if(map[0] + map[1] + map[2] == 3){
//                    count = count + s.length()-j;
//                    break;
//                 }
//             }
//         }
//         return count;
//     }
// }

class Solution {
    public int numberOfSubstrings(String s) {
        int count = 0;
        int[] lastSeen = new int[3];
        Arrays.fill(lastSeen, -1);

        for(int i = 0; i < s.length(); i++){
            lastSeen[s.charAt(i) - 'a'] = i;

            if(lastSeen[0] != -1 && lastSeen[1] != -1 && lastSeen[2] != -1){

                count = count + ( 1 + Math.min(lastSeen[0], Math.min(lastSeen[1], lastSeen[2])));
            }
        }
        return count;
    }
}

//The minimum of last seen indices tells you exactly how many valid starting points exist for the current ending index — turning an O(n²) count into a single addition per step