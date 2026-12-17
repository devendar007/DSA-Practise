class Solution {
    public String foreignDictionary(String[] words) {
      // n-f. h-e   r-n. e-r          h-e-r-n-f

      //so we are going to use topological sort here
         boolean vis[]=new boolean[26];
         for(String s:words){
            for(char ch:s.toCharArray()){
                vis[ch-'a']=true;
            }
         }
      List<List<Integer>> adj=new ArrayList<>();
      for(int i=0;i<26;i++) adj.add(new ArrayList<>());
      for(int i=0;i<words.length-1;i++){
       String s1=words[i];
       String s2=words[i+1];
       if(s1.length()>s2.length()&&s1.startsWith(s2)) return "";
       int len=Math.min(s1.length(),s2.length());
       for(int j=0;j<len;j++){
       
        int n1=s1.charAt(j)-'a';
        int n2=s2.charAt(j)-'a';
        
       if(n1==n2) continue;
        adj.get(n1).add(n2);
     
             
        break;
        
       }
      }
      int indegree[]=new int[26];

      for(int i=0;i<26;i++){
        for(int it:adj.get(i)){
           indegree[it]++;
        }
      }
      Queue<Integer> q=new LinkedList<>();
    for(int i=0;i<26;i++){
        if(indegree[i]==0&&vis[i]) q.add(i);
    } 
    StringBuilder sb=new StringBuilder();
    while(q.size()!=0){
        int node=q.poll();
        sb.append((char)(node+'a'));
        for(int it:adj.get(node)){
            indegree[it]--;
            if(indegree[it]==0) q.add(it);
        }
    }
  for(int i=0;i<26;i++){
    if(indegree[i]!=0&&vis[i]) return "";
  }

 return sb.toString();

    }
}
