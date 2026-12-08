class Solution {
    public boolean isPallindrome(int i,int j,String s){
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)) return false;
            i++;
            j--;
        }
        return true;
    }
    public void helper(int idx,String s,List<List<String>> ans,List<String> ds){
        for(int i=idx;i<s.length();i++){
            if(isPallindrome(idx,i,s)){
          if(i==s.length()-1){
            ds.add(s.substring(idx,i+1));
            ans.add(new ArrayList<>(ds));
            ds.remove(ds.size()-1);
          }else{
            ds.add(s.substring(idx,i+1));
            helper(i+1,s,ans,ds);
            ds.remove(ds.size()-1);
          }
            }
        }
    }
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        helper(0,s,ans,new ArrayList<>());
        return ans;
    }
}
