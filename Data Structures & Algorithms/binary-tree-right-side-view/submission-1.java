class Solution {
    public List<Integer> rightSideView(TreeNode root) {
      List<Integer> ans=new ArrayList<>();
      Queue<TreeNode> q=new LinkedList<>();
      if(root==null) return ans;
      q.add(root);
      while(q.size()!=0){
      int n=q.size();
      int temp=-101;
      for(int i=0;i<n;i++){
        TreeNode node=q.poll();
      temp=node.val;
      if(node.left!=null) q.add(node.left);
      if(node.right!=null) q.add(node.right);

      }
      ans.add(temp);
      }     
      return ans;
    }
}
