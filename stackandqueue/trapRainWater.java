package stackandqueue;

public class trapRainWater {
    //pointer approach is also possible
    
}
class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int[] suffixMax = new int[n];
        suffixMax[n-1] = height[n-1];
        for(int i = n-2; i >= 0; i--){
            if(height[i] > suffixMax[i+1]){
                suffixMax[i] = height[i];
            }else{
                suffixMax[i] = suffixMax[i+1];
            }
        }

        int leftMax = height[0];
        int trap = 0;

        for(int i = 1; i < n-1; i++){
            if(leftMax > height[i] && suffixMax[i] > height[i]){
                trap += (Math.min(leftMax,suffixMax[i]) - height[i]);
            }
            if(height[i] > leftMax) leftMax = height[i];
        }
 
       return trap;
    }
} 