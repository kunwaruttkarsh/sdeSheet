package twopointerandslidingwindow;

import java.util.HashMap;

public class maxFruits {
    
}
// class Solution {
//     public int totalFruit(int[] fruits) {
//         HashMap<Integer, Integer> basket = new HashMap<>();
//         int left = 0;

//         int max = 0;
        

//         for(int right = 0; right < fruits.length; right++){

//              basket.put(fruits[right], 
//                        basket.getOrDefault(fruits[right], 0) + 1);

           
//             while (basket.size() > 2) {
//                 basket.put(fruits[left], basket.get(fruits[left]) - 1);
//                 if (basket.get(fruits[left]) == 0) {
//                     basket.remove(fruits[left]);
//                 }
//                 left++;
//             }

//             max = Math.max(max, right - left + 1);

//         }

//         return max;
//     }
// }

class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> basket = new HashMap<>();
        int left = 0;
        int right = 0;
        int max = 0;
        

        while(right < fruits.length){

            basket.put(fruits[right], basket.getOrDefault(fruits[right],0) + 1);

            if(basket.size() > 2){
                basket.put(fruits[left], basket.get(fruits[left]) -1 );
                if(basket.get(fruits[left]) == 0) basket.remove(fruits[left]);

                left++;
            }

            if(basket.size() <= 2){
                max = Math.max(max, right-left+1);
            }
            right++;
        }

        return max;
    }
}