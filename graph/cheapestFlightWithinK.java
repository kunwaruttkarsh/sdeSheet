package graph;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class cheapestFlightWithinK {
    
}
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adj.add(new ArrayList<Pair> ());
        }
        for(int i = 0; i < flights.length; i++){
            adj.get(flights[i][0]).add(new Pair(flights[i][1], flights[i][2]));
        }

        // change in dijkstra since no. of stops and price both matter
        int[][] prices = new int[n][k+2];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < k+2; j++){
                prices[i][j] = (int) 1e9;
            }
        }

        prices[src][0] = 0;

        PriorityQueue<Tuple> pq = new PriorityQueue<>((x,y) -> x.price - y.price);
        pq.add(new Tuple(0,src,0));

        while(!pq.isEmpty()){
            Tuple t = pq.poll();
            int price = t.price;
            int node = t.node;
            int stops = t.stops;

            if(stops == k+1) continue;

            for(Pair it : adj.get(node)){
                int adjNode = it.first;
                int rate = it.second;
                
                int newPrice = price + rate;

                if(newPrice < prices[adjNode][stops+1]){
                    prices[adjNode][stops+1] = newPrice;

                    pq.add(new Tuple(newPrice,adjNode,stops+1));
                }
            }

        }
        int ans = (int) 1e9;
        for(int i = 0; i < k+2; i++){
            if(prices[dst][i] < ans){
                ans = prices[dst][i];
            }
        }

        if(ans == 1e9) return -1;

        return ans;


    }
}

class Tuple{
    int price;
    int node;
    int stops;
    Tuple(int price, int node, int stops){
        this.price = price;
        this.node = node;
        this.stops = stops;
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