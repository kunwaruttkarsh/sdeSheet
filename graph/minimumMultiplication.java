package sdeSheet.graph;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class minimumMultiplication {
    
}
// User function Template for Java

class Solution {
    int minimumMultiplications(int[] arr, int start, int end) {
       int [] dist = new int[100000];
       Arrays.fill(dist,(int)1e9);
       dist[start] = 0;
       
       //queue here is more optimal than priority queue 
       // min heap since weight of each edge is 1 if weight diff then pq would have been more optimal 
       Queue<Pair> pq = new LinkedList<>();
       pq.add(new Pair(0,start));
       
       while(!pq.isEmpty()){
           Pair p = pq.poll();
           int node = p.second;
           int times = p.first;
           
           if(node == end) return times;
           
           for(int i : arr){
               int nNode = node*i;
               nNode = nNode%100000;
               if(dist[nNode] > times+1){
                   dist[nNode] = times+1;
                   pq.add(new Pair(times+1, nNode));
               }
           }
       }
       return -1;
        
        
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