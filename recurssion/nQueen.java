import java.util.ArrayList;
import java.util.*;
public class nQueen {
    
}
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(0, board, ans);
        return ans;
    }

    private void solve(int row, char[][] board, List<List<String>> ans) {
        int n = board.length;

        if (row == n) {
            ans.add(construct(board));
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 'Q';

                solve(row + 1, board, ans);

                board[row][col] = '.'; 
            }
        }
    }

    private boolean isSafe(char[][] board, int row, int col) {
        int n = board.length;

        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') return false;
        }
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 'Q') return false;
        }

        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 'Q') return false;
        }

        return true;
    }

    private List<String> construct(char[][] board) {
        List<String> res = new ArrayList<>();
        for (char[] row : board) {
            res.add(new String(row));
        }
        return res;
    }
}

// a better solution will be use hash arrays for safe checking
// three boolean arrays one for column and other two for diagonals of length2*n-1 calculate index of diagnol arrays using math formula
