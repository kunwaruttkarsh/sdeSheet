package binarysearch;

import java.util.PriorityQueue;

public class gasStation {
    
}
class Solution {
    public double minMaxDist(int[] stations, int K) {
        
        int n = stations.length;
        if(n <= 1) return 0;
        int[] placed = new int[n-1];
        
        for(int i = 1; i <= K; i++){
            
            double maxSec = -1;
            int maxInd = -1;
            
            for(int j = 0; j < n-1; j++){
                double diff = stations[j+1]-stations[j];
                double sectionLength = diff/(double)(placed[j]+1);
                
                if(sectionLength > maxSec){
                    maxSec = sectionLength;
                    maxInd = j;
                }
                
            }
            
            placed[maxInd]++;
        }
        
        double maxGap = -1;
        
        for(int i = 0; i < n-1; i++){
            
            double diff = stations[i+1]-stations[i];
            double sectionLength = diff/(double)(placed[i]+1);
            
            maxGap = Math.max(maxGap, sectionLength);
        }
        
        return maxGap;
        
    }
}

//using pq
class Solution2 {
    public double minMaxDist(int[] stations, int K) {

        int n = stations.length;
        if (n <= 1) return 0;

        int[] placed = new int[n - 1];

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (x, y) -> Double.compare(y.a, x.a) 
        );

        for (int i = 0; i < n - 1; i++) {
            pq.add(new Pair((double)(stations[i + 1] - stations[i]), i));
        }

        for (int i = 1; i <= K; i++) {
            Pair p = pq.poll();

            int idx = p.b;
            placed[idx]++;

            double newGap = (double)(stations[idx + 1] - stations[idx]) / (placed[idx] + 1);
            pq.add(new Pair(newGap, idx));
        }

        return pq.peek().a; 
    }
}

class Pair {
    double a;
    int b;

    Pair(double a, int b) {
        this.a = a;
        this.b = b;
    }
}

class Solution3 {
    public double minMaxDist(int[] stations, int K) {

        double low = 0;
        double high = 0;

        for (int i = 1; i < stations.length; i++) {
            high = Math.max(high, stations[i] - stations[i - 1]);
        }

        double diff = 1e-6;

        ///check here is the change 
        /// 
        while ((high - low) > diff) {
            double mid = low + (high - low) / 2.0;

            int cnt = noOfGasStationsRequired(mid, stations);

            if (cnt > K) {
                low = mid;
            } else {
                high = mid;
            }
        }

        return high;
    }

    int noOfGasStationsRequired(double dist, int[] stations) {
        int cnt = 0;

        for (int i = 1; i < stations.length; i++) {
            double gap = stations[i] - stations[i - 1];
            cnt += (int)Math.ceil(gap / dist) - 1;
        }

        return cnt;
    }
}
