package binarysearch;

public class capacityShip {
    
}
class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int total = 0;
        int maxWeight = weights[0];

        for(int weight : weights){
            total += weight;
            maxWeight = Math.max(maxWeight, weight);

        }

        int low = maxWeight;
        int high = total;

        int capacity = total;

        while(low <= high){
            int mid = ((high-low)/2)+low;
            
            if(check(mid, weights, days)){
                capacity = mid;
                high = mid-1;
            }else{
                low = mid+1;
            }

        }

        return capacity;
        
    }

    public boolean check(int cap, int[] weights, int days){
        int i = cap;
        int reqDays = 1;
        for(int weight : weights){
           if(weight > i){
            reqDays++;
            i = cap - weight;
           }else{
            i -= weight;
           }
        }

        return reqDays <= days;
    }
} 