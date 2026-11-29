class Solution {
    //we will be using simple recursion here
    public TreeNode invertTree(TreeNode root) {
   if(root==null) return null;
   TreeNode left=invertTree(root.left);
   TreeNode right =invertTree(root.right);
   // through this we will get the left and right value of node , so now we will perform simple swap here
   TreeNode temp=left;
   root.left=right;
   root.right=temp;
   return root;
   
    }
}
