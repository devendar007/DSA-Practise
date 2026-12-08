class Solution {
    public void helper(int i,int j,List<String> ans,StringBuilder sb){
        if(i==0&&j==0){
            String s=sb.toString();
            ans.add(s);
            return;
        }
        if(i>0){
            sb.append("(");
            helper(i-1,j,ans,sb);
            sb.deleteCharAt(sb.length()-1);
        }
        if(j>i){
            sb.append(")");
                helper(i,j-1,ans,sb);
                sb.deleteCharAt(sb.length()-1);
            
        }
    }
    public List<String> generateParenthesis(int n) {
    List<String> ans=new ArrayList<>();
    helper(n,n,ans,new StringBuilder());
    return ans;
    }
}
