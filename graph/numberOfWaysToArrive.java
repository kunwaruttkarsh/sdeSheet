package sdeSheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class numberOfWaysToArrive {
    
}
class Solution {
    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<Pair>());
        }
        for(int i = 0; i < roads.length; i++){
            adj.get(roads[i][0]).add(new Pair(roads[i][1], roads[i][2]));
            adj.get(roads[i][1]).add(new Pair(roads[i][0], roads[i][2]));
        }

        long[] dist = new long[n];
        int[] ways = new int[n];

        int mod = (int)1e9 + 7;

        Arrays.fill(dist, Long.MAX_VALUE);
        Arrays.fill(ways,0);

        dist[0] = 0;
        ways[0] = 1;

        PriorityQueue<Pair> pq = new PriorityQueue<>((x,y) -> Long.compare(x.first, y.first));
        pq.add(new Pair(0,0));

        while(!pq.isEmpty()){
            Pair p = pq.poll();
            long dis = p.first;
            int node = p.second;

            if(dis > dist[node]) continue;

            for(Pair it : adj.get(node)){
                int adjNode = (int)it.first;
                long weight = it.second;

                if(dis + weight < dist[adjNode]){
                    ways[adjNode] = ways[node];
                    dist[adjNode] = dis + weight;
                    pq.add(new Pair(dis + weight, adjNode));
                }else if(dis + weight == dist[adjNode]){
                    ways[adjNode] = (ways[node] + ways[adjNode])%mod;
                }

            }
        }
        return ways[n-1]%mod;
        
    }
} 
class Pair{
    long first;
    int second;

    Pair(long first, int second){
        this.first = first;
        this.second = second;
    }

} 