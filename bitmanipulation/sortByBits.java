package bitmanipulation;

import java.util.PriorityQueue;

public class sortByBits {
    
}
class Solution {
    public int[] sortByBits(int[] arr) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> {
                                                                   if(a[0] == b[0])
                                                                   return Integer.compare(a[1], b[1]);
                                                                  return Integer.compare(a[0], b[0]);
                                                                });
        for(int i = 0; i < arr.length; i++){
            int count = 0;
            int n = arr[i];
            while(n>0){
            n = n & (n-1);
            count++;
            }
            pq.add(new int[]{count, arr[i]});
        }
        int idx = 0;
        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            arr[idx] = curr[1];
            idx++;
        }
        return arr;
    }
}
