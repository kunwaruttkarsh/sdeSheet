package bitmanipulation;

public class minBitFlip {
    
}
class Solution {
    public int minBitFlips(int start, int goal) {
        int count = 0;
        while (start > 0 || goal > 0){
            int a = start & 1;
            int b = goal & 1;
            if(a != b) count++;
            start = start >> 1;
            goal = goal >> 1;
        }
        return count;
    }
}
//  public int minBitFlips(int start, int goal) {
//         int count = 0; 
//         while (start != 0 || goal != 0 ){
//             if(goal%2 != start%2 ){
//                 count++;
//             }
//             goal /= 2;
//             start /= 2;
//         }
//         return count;
//     }