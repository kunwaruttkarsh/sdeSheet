package sdeSheet.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class eventualSafeStatesBfs {
    
     List<Integer> eventualSafeNodes(int v, List<List<Integer>> adj){
        
        List<List<Integer>> adjRev = new ArrayList<>(v);
        for(int i = 0; i < v; i++){
            adjRev.add(new ArrayList<>());
        }

        int [] inDegree = new int[v];
        for(int i = 0; i < v; i++){
            for(int it : adj.get(i)){
                adjRev.get(it).add(i);
                inDegree[i]++;
            }
        }

        Queue <Integer> q = new LinkedList<>();
        List<Integer> safeNodes = new ArrayList<>();
        for(int i = 0; i < inDegree.length; i++){
            if(inDegree[i] == 0 ){
                q.add(i);
            }
        }

        while(!q.isEmpty()){
            int node = q.poll();
            safeNodes.add(node);
            for(int it : adjRev.get(node)){
                inDegree[it]--;
                if(inDegree[it] == 0) q.add(it);

            }
        }
        Collections.sort(safeNodes);
        return safeNodes;
        
    }
    
}
