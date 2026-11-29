class Solution {

    public String encode(List<String> strs) {
    StringBuilder sb=new StringBuilder();
    for(String s:strs){
        sb.append(s.length()).append("#").append(s);
    }
    String s=new String(sb);
    return s;
    }

    public List<String> decode(String str) {
   //lets decode
      List<String> ans=new ArrayList<>();
      int j=0;
      int i=0;
      while(i<str.length()){
        while(str.charAt(j)!='#') j++;
        int len=Integer.parseInt(str.substring(i,j));
       String t=str.substring(j+1,j+1+len);
       ans.add(t);
        i=j+1+len;
        j=i;
      }
      return ans;
    }
}
