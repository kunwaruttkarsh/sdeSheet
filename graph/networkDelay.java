package sdeSheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class networkDelay {

    
}
class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i < n+1; i++){
            adj.add(new ArrayList<Pair>());
        }
        for(int i = 0; i < times.length; i++){
            adj.get(times[i][0]).add(new Pair(times[i][1],times[i][2]));
        }

        int[] time = new int[n+1];
        Arrays.fill(time,(int)1e9);
        time[k] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> x.first - y.first);

        pq.add(new Pair(0,k));

        while(!pq.isEmpty()){
            Pair p = pq.poll();
            int node = p.second;
            int timeTaken = p.first;

            if(timeTaken > time[node]) continue;

            for(Pair it : adj.get(node)){
                int adjNode = it.first;
                int weight = it.second;
                if(timeTaken + weight < time[adjNode]){
                    time[adjNode] = timeTaken + weight;
                    pq.add(new Pair(time[adjNode], adjNode));
                }
            }
        }
       
        int minTime = 0;
        for(int i = 1; i < n+1; i++){
            
            if(time[i] == 1e9) return -1;

           minTime = Math.max(minTime, time[i]);
        }

        return minTime;

    }
}
class Pair{
    int first;
    int second;
     Pair(int first, int second){
        this.first = first;
        this.second = second;
     }
     
     
}