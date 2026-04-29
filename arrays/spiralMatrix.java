import java.util.Arrays;
public class spiralMatrix {
    
}


class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Solution {
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] result = new int[m][n];
        
        for (int[] row : result) {
            Arrays.fill(row, -1);
        }

        int i = 0, j = 0;
        int mStart = 0, mEnd = m - 1;
        int nStart = 0, nEnd = n - 1;
        int direction = 0;

        while (head != null) {
            result[i][j] = head.val;
            head = head.next;

            if (direction == 0) { // moving right
                if (j < nEnd) {
                    j++;
                } else {
                    mStart++;
                    i++;
                    direction = 1;
                }
            } else if (direction == 1) { // moving down
                if (i < mEnd) {
                    i++;
                } else {
                    nEnd--;
                    j--;
                    direction = 2;
                }
            } else if (direction == 2) { // moving left
                if (j > nStart) {
                    j--;
                } else {
                    mEnd--;
                    i--;
                    direction = 3;
                }
            } else if (direction == 3) { // moving up
                if (i > mStart) {
                    i--;
                } else {
                    nStart++;
                    j++;
                    direction = 0;
                }
            }
        }

        return result;
    }
}

