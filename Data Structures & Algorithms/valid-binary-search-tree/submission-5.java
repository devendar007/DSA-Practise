class Solution {
    int prev=(int)1e9;
    public boolean isValidBST(TreeNode root) {
        if(root==null) return true;
   //most important property that i forgot was that , inorder traversal of bst is sorted
       boolean left=isValidBST(root.left);
       if(prev==(int)1e9) prev=root.val;
       else if(root.val<=prev) return false;
       prev=root.val;
       boolean right=isValidBST(root.right);
       return left&&right;

    }
}
