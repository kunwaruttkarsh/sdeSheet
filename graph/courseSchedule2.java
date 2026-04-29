package graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class courseSchedule2 {
    
}
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        ArrayList<ArrayList<Integer>> adjList = new ArrayList<>();
        for(int i = 0; i < numCourses; i++){
            adjList.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for(int[] pre : prerequisites){
            adjList.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0) q.add(i);
        }

        int[] order = new int[numCourses];
        int idx = 0;

        while(!q.isEmpty()){
            int node = q.poll();
            order[idx++] = node;

            for(int it : adjList.get(node)){
                indegree[it]--;
                if(indegree[it] == 0) q.add(it);
            }
        }

      
        if(idx != numCourses) return new int[0];

        return order;
    }
}

