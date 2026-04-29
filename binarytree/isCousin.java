public class isCousin {
    public static void main(String[] args) {
        // Example usage
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        isCousin obj = new isCousin();
        System.out.println(obj.isCousins(root, 4, 6)); // Output: true
    }

    public boolean isCousins(TreeNode root, int x, int y) {
        TreeNode xx = findNode(root,x);
        TreeNode yy = findNode(root,y);

        return( 
            level(xx,root,0)==level(yy,root,0) && !isSibling(root,xx,yy)
            );
    }
    public boolean isSibling(TreeNode root, TreeNode xx, TreeNode yy){
        if(root==null) return false;
        
        return ((root.left==xx && root.right==yy) || (root.left==yy && root.right==xx) || isSibling(root.right,xx,yy) || isSibling(root.left,xx,yy)); 
    }

    public int level(TreeNode xx, TreeNode root, int level){
        if(root==null) return 0;
        if(root==xx) return level;

        int l = level(xx,root.left,level+1);
        if(l != 0 ) return l;
        
        return level(xx,root.right,level+1);

    }

    public TreeNode findNode(TreeNode root, int x){
        if(root==null) return null;
        if(root.val==x) return root;
         
        TreeNode n = findNode(root.left,x);
        if(n != null) return n;

        return findNode(root.right,x);
    }
}