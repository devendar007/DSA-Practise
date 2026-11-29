class Solution {
    int i=0;
    public TreeNode helper(int j,int n,int pre[],int in[],Map<Integer,Integer> mp){
        if(j>n) return null;
        TreeNode node=new TreeNode(pre[i++]);
        int idx=mp.get(node.val);


     node.left=helper(j,idx-1,pre,in,mp);
     node.right=helper(idx+1,n,pre,in,mp);
     return node;

    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        TreeNode root=new TreeNode(100);
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int  i=0;i<inorder.length;i++) mp.put(inorder[i],i);
       return helper(0,preorder.length-1,preorder,inorder,mp);
        

    }
}
