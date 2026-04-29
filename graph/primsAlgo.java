package sdeSheet.graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.PriorityQueue;

public class primsAlgo {
      public int[][] minCostConnectPoints(ArrayList<ArrayList<int[]>> adj) {
        int n = adj.size();

        int cost = 0;
        boolean [] vis = new boolean[n];
        Arrays.fill(vis, false);
        int[][] mst = new int [n-1][2];
        int index = 0;

        PriorityQueue<int []> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[0],b[0]));
        pq.add(new int[]{0,0,-1});

        while(!pq.isEmpty()){
            int[] curr = pq.poll();
            int weight = curr[0];
            int node = curr[1];
            int parent = curr[2];

            if(vis[node]) continue;

            vis[node] = true;
            if(parent != -1){
                mst[index][0] = parent;
                mst[index][1] = node;
                index++;
            } 
            cost += weight;

            for(int[] it : adj.get(node)){
                int adjNode = it[0];
                int val = it[1];

                if(!vis[adjNode]){
                    pq.add(new int[]{val, adjNode, node});
                }
            }
        }
        return mst;



    }
    
}
