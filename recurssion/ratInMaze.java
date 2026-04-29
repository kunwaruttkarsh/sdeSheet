import java.util.ArrayList;
public class ratInMaze {
    
}
class Solution {
    public ArrayList<String> ratInMaze(int[][] maze) {

        int n = maze.length;
        ArrayList<String> ans = new ArrayList<>();

        if (maze[0][0] == 0) return ans;

        boolean[][] vis = new boolean[n][n];

        solver(maze, 0, 0, "", ans, vis);

        return ans;
    }

    private void solver(int[][] maze, int row, int col, String path,
                        ArrayList<String> ans, boolean[][] vis) {

        int n = maze.length;

        if (row == n - 1 && col == n - 1) {
            ans.add(path);
            return;
        }

        vis[row][col] = true;

        int[] drow = {1, 0, 0, -1};
        int[] dcol = {0, -1, 1, 0};
        char[] move = {'D', 'L', 'R', 'U'};

        for (int i = 0; i < 4; i++) {

            int nrow = row + drow[i];
            int ncol = col + dcol[i];

            if (nrow >= 0 && nrow < n &&
                ncol >= 0 && ncol < n &&
                maze[nrow][ncol] == 1 &&
                !vis[nrow][ncol]) {

                solver(maze, nrow, ncol, path + move[i], ans, vis);
            }
        }

        vis[row][col] = false; 
    }
}