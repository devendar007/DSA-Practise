class Solution {
    public int maxDepth(TreeNode root) {
        // let me fixx my camera
        if(root==null) return 0;
        int maxLeft=1+maxDepth(root.left);
        int maxRight=1+maxDepth(root.right);
        return Math.max(maxLeft,maxRight);
    }
}
