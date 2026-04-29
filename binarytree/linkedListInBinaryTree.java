/**
 * InnerListNode
 */
public class  linkedListInBinaryTree {

   
}

 class ListNode {
     int val;
      ListNode next;
      ListNode() {}
    ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 }
 class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
   }
 }

class Solution {
    public boolean isSubPath(ListNode head, TreeNode root) {


        if (root == null) return false;//empty list

        return checkPath(head, root) || isSubPath(head, root.left) || isSubPath(head, root.right);
    }

    private boolean checkPath(ListNode head, TreeNode node) {
        if (head == null) return true; //list ends
        if (node == null) return false; //tree terminates 
        if (head.val != node.val) return false; //value does not match
    
        //check in right and lefzt subtree
        return checkPath(head.next, node.left) || checkPath(head.next, node.right);
    }
}
