public class maxPathSum {
    
}
class Solution {
    public int maxSum=Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        pathSum(root);
        return maxSum;
    }
    int pathSum(TreeNode root){
        if (root==null) return 0;
        int lSum = Math.max(0,pathSum(root.left));
        int rSum = Math.max(0,pathSum(root.right));
        
        maxSum = Math.max(maxSum,root.val+lSum+rSum);
       return root.val+Math.max(lSum,rSum);
      
    }
}