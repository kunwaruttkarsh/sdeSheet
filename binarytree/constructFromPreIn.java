import java.util.HashMap;
import java.util.Map;

public class constructFromPreIn {
    
}
// class Solution {
//     public TreeNode buildTree(int[] preorder, int[] inorder) {
//         if(preorder.length==0) return null;

//         int r = preorder[0];
//         int index = 0;

//         for(int i=0; i<inorder.length; i++){
//             if(r==inorder[i]) index=i;
//         }

//         TreeNode root = new TreeNode(r);

//         root.left = buildTree(Arrays.copyOfRange(preorder,1,index+1), Arrays.copyOfRange(inorder,0,index));
//         root.right = buildTree(Arrays.copyOfRange(preorder,index+1,preorder.length), Arrays.copyOfRange(inorder,index+1,inorder.length));

//         return root;

    
//     }
// }

class Solution {
    private Map<Integer, Integer> inorderMap;
    private int preorderIndex;

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        inorderMap = new HashMap<>();
        preorderIndex = 0;

       
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        return buildTreeHelper(preorder, 0, inorder.length - 1);
    }

    private TreeNode buildTreeHelper(int[] preorder, int inStart, int inEnd) {
        if (inStart > inEnd) return null;

        int rootVal = preorder[preorderIndex++];
        TreeNode root = new TreeNode(rootVal);

        int rootIndex = inorderMap.get(rootVal);

        root.left = buildTreeHelper(preorder, inStart, rootIndex - 1);
        root.right = buildTreeHelper(preorder, rootIndex + 1, inEnd);

        return root;
    }
}
// This code constructs a binary tree from its preorder and inorder traversals. It uses a HashMap to store the indices of the inorder elements for quick access, and a recursive helper function to build the tree. The time complexity is O(n) and the space complexity is O(n) due to the HashMap and recursion stack.
// The tree is built by first creating the root node from the first element of the preorder array, then recursively constructing the left and right subtrees using the indices from the inorder array.