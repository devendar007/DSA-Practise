class Solution {
    int max=Integer.MIN_VALUE;
    public int helper(TreeNode root){
      if(root==null) return 0;
  
      int left=helper(root.left);
      int right=helper(root.right);
      max=Math.max(max,left+right);
      return 1+Math.max(left,right);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        helper(root);
        return max;
    }
}
