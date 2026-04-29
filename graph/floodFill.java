package sdeSheet.graph;

public class floodFill {
    
}
class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n =  image.length;
        int m = image[0].length;
        boolean vis[][] = new boolean[n][m];
        int xcolor = image[sr][sc];

        int[][] ans = image;
        
        dfs(sr,sc,vis,ans,xcolor,color);
        return ans;

    }
    private static void dfs(int sr, int sc, boolean[][] vis, int[][] image, int xcolor, int color){
        image[sr][sc] = color;
        vis[sr][sc] = true;
        int n =  image.length;
        int m = image[0].length;

        int delrow [] = {-1,0,1,0};
        int delcol[] = {0,1,0,-1};

        for(int i = 0; i < 4; i++){

                int nrow = sr + delrow[i];
                int ncol = sc + delcol[i];
                if(nrow >= 0 && nrow < n &&
                   ncol >= 0 && ncol < m &&
                   image[nrow][ncol] == xcolor && vis[nrow][ncol] == false){
                    dfs(nrow, ncol, vis, image, xcolor, color);
                   }
            } 
        

    }
}