import java.util.LinkedList;
import java.util.ArrayList;

import java.util.List;
import java.util.Queue;

public class levelOrder {
    
}
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
     List<List<Integer>> list = new LinkedList<List<Integer>>();
     Queue<TreeNode> queue = new LinkedList<TreeNode> ();
     if(root == null) return list;
     queue.offer(root);
     while(!queue.isEmpty()){
        int size = queue.size();
        List<Integer> subList = new LinkedList<Integer> ();
        for(int i=0;i<size;i++){
            if(queue.peek().left!=null) queue.offer(queue.peek().left);
            if(queue.peek().right!=null) queue.offer(queue.peek().right);
            subList.add(queue.poll().val);
        }
        list.add(subList);

     }
     return list;
    }
}

class Solution2 {
    public List<List<Integer>> levelOrder(TreeNode root) {
        
        Queue<Pair> q = new LinkedList<>();
        List<List<Integer>> levelOrder = new ArrayList<>();
        if(root == null ) return levelOrder;
        q.add(new Pair(root, 0));

        while(!q.isEmpty()){
           Pair p = q.poll();
           TreeNode curr = p.node;
           int level = p.level;


           if(level == levelOrder.size()){
            levelOrder.add(new ArrayList<>());
           }
           
           levelOrder.get(level).add(curr.val);

           if(curr.left != null) q.add(new Pair(curr.left, level+1));
           if(curr.right != null) q.add(new Pair(curr.right, level+1));


        }

        return levelOrder;
    }

    class Pair{
        TreeNode node;
        int level;
        
        Pair(TreeNode node, int level){
            this.node = node;
            this.level = level;
        }

    }
}