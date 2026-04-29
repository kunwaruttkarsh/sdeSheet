import java.util.HashMap;
import java.util.Map;

public class constructFromPostIn {
    
}
class Solution {
    private Map<Integer, Integer> inorderMap;
    private int postorderIndex;

    public TreeNode buildTree(int[] inorder, int[] postorder) {
        if (postorder.length == 0) return null;

        inorderMap = new HashMap<>();
        postorderIndex = postorder.length - 1;

        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        return buildTreeHelper(postorder, 0, inorder.length - 1);
    }

    private TreeNode buildTreeHelper(int[] postorder, int inStart, int inEnd) {
        if (inStart > inEnd) return null;

        int rootVal = postorder[postorderIndex--];
        TreeNode root = new TreeNode(rootVal);

        int rootIndex = inorderMap.get(rootVal);

      
        root.right = buildTreeHelper(postorder, rootIndex + 1, inEnd);
        root.left = buildTreeHelper(postorder, inStart, rootIndex - 1);

        return root;
    }
}
// This code constructs a binary tree from its inorder and postorder traversals. It uses a HashMap to store the indices of the inorder elements for quick access, and a recursive helper function to build the tree. The time complexity is O(n) and the space complexity is O(n) due to the HashMap and recursion stack.
// The tree is built by first creating the root node from the last element of the postorder array, then recursively constructing the right and left subtrees using the indices from the inorder array.