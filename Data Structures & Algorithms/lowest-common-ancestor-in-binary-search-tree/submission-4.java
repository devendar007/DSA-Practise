class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        //before starting the solution ; lets recall properties of bst
        //left subtree value should be less than rooot, and right subtree values should be greater than root
        if((p.val>root.val&&q.val<root.val)||p.val<root.val&&q.val>root.val) return root;
        if(p==root||q==root) return root;
        if(p.val>root.val&&q.val>root.val) return lowestCommonAncestor(root.right,p,q);
        else return lowestCommonAncestor(root.left,p,q);
       
    }
}
