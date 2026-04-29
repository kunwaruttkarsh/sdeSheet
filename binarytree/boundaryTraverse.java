package binarytree;
import java.util.*;

public class boundaryTraverse {
    
}
/************************************************************

 Following is the Binary Tree node structure:

 class TreeNode {
     int data;
     TreeNode left;
     TreeNode right;

     TreeNode(int data) {
         this.data = data;
         this.left = null;
         this.right = null;
     }
 }

 ************************************************************/


 class Solution {
     public static List<Integer> traverseBoundary(TreeNode root) {
         List<Integer> res = new ArrayList<>();
         if (root == null) {
             return res;
         }
         
         if (!isLeaf(root)) {
             res.add(root.data);
         }
 
         addLeft(root.left, res);
         addLeaf(root, res);
         addRight(root.right, res);
 
         return res;
     }
 
     private static void addLeft(TreeNode root, List<Integer> res) {
         while (root != null) {
             if (!isLeaf(root)) {
                 res.add(root.data);
             }
             if (root.left != null) {
                 root = root.left;
             } else {
                 root = root.right;
             }
         }
     }
 
     private static void addLeaf(TreeNode root, List<Integer> res) {
         if (root == null) {
             return;
         }
         if (isLeaf(root)) {
             res.add(root.data);
         } else {
             addLeaf(root.left, res);
             addLeaf(root.right, res);
         }
     }
 
     private static void addRight(TreeNode root, List<Integer> res) {
         Stack<Integer> stack = new Stack<>();
         while (root != null) {
             if (!isLeaf(root)) {
                 stack.push(root.data);
             }
             if (root.right != null) {
                 root = root.right;
             } else {
                 root = root.left;
             }
         }
         while (!stack.isEmpty()) {
             res.add(stack.pop());
         }
     }
 
     private static boolean isLeaf(TreeNode root) {
         if (root == null) {
             return false;
         }
         if (root.left == null && root.right == null) {
             return true;
         } else {
             return false;
         }
     }
 }
 