package stackandqueue;

import java.util.Arrays;
import java.util.Comparator;

public class carFleets {

    
}
class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        //Stack<Double> st = new Stack<>();
        int[][] combine = new int[position.length][2];

        for(int i = 0; i < position.length; i++){
            combine[i][0] = position[i];
            combine[i][1] = speed[i];
        }

        double maxTime = 0;
        int fleets = 0;

        Arrays.sort(combine, Comparator.comparingInt(o -> o[0]));

        for(int i = position.length-1; i >= 0; i--){
            double currentTime = (double)(target - combine[i][0])/combine[i][1];

            // if(!st.isEmpty() && currentTime <= st.peek()){
            //     continue;
            // }else{
            //     st.push(currentTime);
            // }

            if(currentTime > maxTime){
                maxTime = currentTime;
                fleets++;
            }
        }

        //return st.size();
        return fleets;
    }
}