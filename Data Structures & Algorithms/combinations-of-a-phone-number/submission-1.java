class Solution {
    public void helper(int idx ,String digits,Map<Integer,String> mp,List<String> ans,StringBuilder sb){
        if(digits.length()==idx){
         String t=sb.toString();
         ans.add(t);
         return;   
        }
        int num=digits.charAt(idx)-'0';
        String t=mp.get(num);
        for(int i=0;i<t.length();i++){
            sb.append(t.charAt(i));
            helper(idx+1,digits,mp,ans,sb);
            sb.deleteCharAt(sb.length()-1);
        }
    }
    public List<String> letterCombinations(String digits) {
        Map<Integer,String> mp=new HashMap<>();
        
        mp.put(2,"abc");
        mp.put(3,"def");
        mp.put(4,"ghi");
        mp.put(5,"jkl");
        mp.put(6,"mno");
        mp.put(7,"pqrs");
        mp.put(8,"tuv");
        mp.put(9,"wxyz");
        List<String> ans=new ArrayList<>();
        if(digits.length()==0) return ans;
        helper(0,digits,mp,ans,new StringBuilder());
        return ans;
    }
}
