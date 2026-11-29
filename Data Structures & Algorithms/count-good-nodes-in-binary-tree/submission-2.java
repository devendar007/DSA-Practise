
class Solution {
    public void helper(TreeNode root,int max,List<Integer> count){
        if(root==null) return ;
        if(root.val>=max){
            count.set(0,count.get(0)+1);
        }
        max=Math.max(max,root.val);
        helper(root.left,max,count);
        helper(root.right,max,count);
    }
    public int goodNodes(TreeNode root) {
        //we will be using nlr. iteratiojn here:  means ->. visit then move to left,then move to right
        ArrayList<Integer> count=new ArrayList<>();
        count.add(0);
        helper(root,root.val,count);
        return count.get(0);
    }
}
