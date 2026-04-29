import java.util.*;

 class TreeNode {
     int data;
     TreeNode left;
     TreeNode right;
    public int val;
     TreeNode() {
         this.data = 0;
         this.left = null;
         this.right = null;
     }
     TreeNode(int data) {
         this.data = data;
         this.left = null;
         this.right = null;
     }
     TreeNode(int data, TreeNode left, TreeNode right) {
         this.data = data;
         this.left = left;
         this.right = right;
     }
 };


 

 class Pair {
     TreeNode node;
     int num; // Used to track the stage (1 = Preorder, 2 = Inorder, 3 = Postorder)
 
     public Pair(TreeNode node, int num) {
         this.node = node;
         this.num = num;
     }
 }
 
 public class preInPost {
     public static List<List<Integer>> getTreeTraversal(TreeNode root) {
 
         if (root == null) return new ArrayList<>();
         Stack<Pair> st = new Stack<>();
         List<Integer> pre = new ArrayList<>();
         List<Integer> in = new ArrayList<>();
         List<Integer> post = new ArrayList<>();
 
         
 
         st.push(new Pair(root, 1));
 
         while (!st.isEmpty()) {
             Pair top = st.pop();
 
             if (top.num == 1) { // Preorder
                 pre.add(top.node.data);
                 top.num++;
                 st.push(top); // Push it back with updated num
 
                 if (top.node.left != null) {
                     st.push(new Pair(top.node.left, 1));
                 }
             } 
             else if (top.num == 2) { // Inorder
                 in.add(top.node.data);
                 top.num++;
                 st.push(top); // Push it back with updated num
 
                 if (top.node.right != null) {
                     st.push(new Pair(top.node.right, 1));
                 }
             } 
             else { // Postorder
                 post.add(top.node.data);
             }
         }
 
         return Arrays.asList(in, pre , post);
     }
 }

//  import java.util.*;

// public class Solution {
//     public static List<List<Integer>> getTreeTraversal(TreeNode root) {
//         List<Integer> pre = new ArrayList<>();
//         List<Integer> in = new ArrayList<>();
//         List<Integer> post = new ArrayList<>();

//         traverse(root, pre, in, post);

//         return Arrays.asList(pre, in, post);
//     }

//     private static void traverse(TreeNode node, List<Integer> pre, List<Integer> in, List<Integer> post) {
//         if (node == null) return;

//         // Preorder: Visit the root first
//         pre.add(node.data);
        
//         // Recur on left subtree
//         traverse(node.left, pre, in, post);
        
//         // Inorder: Visit the left subtree first, then the root
//         in.add(node.data);
        
//         // Recur on right subtree
//         traverse(node.right, pre, in, post);
        
//         // Postorder: Visit the root last
//         post.add(node.data);
//     }
// }
