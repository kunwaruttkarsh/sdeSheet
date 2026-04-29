public class maxDiameter {
    
}
class Solution {
    int maxDia = 0;
    public int maxDiameter(TreeNode root) {
        if (root == null) return 0;
       height(root);
       return maxDia;
       }

    private int height(TreeNode node) {
        if (node == null) return 0;
        int leftDepth = height(node.left);
        int rightDepth = height(node.right);
        maxDia = Math.max(maxDia, leftDepth + rightDepth);
        return Math.max(leftDepth, rightDepth) + 1;
    }
}
