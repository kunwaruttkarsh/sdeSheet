package binarysearch;

public class sqrt {
    
}
class Solution {
    public int mySqrt(int x) {
        if(x == 0 || x == 1) return x;

        long low = 1;
        long high = x/2;

        while(low <= high){
            long mid  = (long)((high-low)/2)+low;
            
            if(mid*mid <= x && (mid+1)*(mid+1) > x){
                return (int)mid;
            }else if(mid*mid < x){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return -1;
    }
}