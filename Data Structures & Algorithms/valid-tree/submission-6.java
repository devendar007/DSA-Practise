class Solution {
    public boolean helper(int node,int par,int n,List<List<Integer>> adj,boolean vis[]){
     vis[node]=true;
      for(int it:adj.get(node)){
        if(vis[it]){
            if(par!=it){
                 
            return true;
            }
        }else{
            if(helper(it,node,n,adj,vis)){
              
             return true;
            }
        }
       
      }
      return false;
    }
    public boolean validTree(int n, int[][] edges) {
// properties of trees:  1-there is no cycle,  2-all nodes are connected
  List<List<Integer>> adj=new ArrayList<>();
  for(int i=0;i<n;i++) adj.add(new ArrayList<>());
  for(int edge[]:edges){
    int  u=edge[0];
    int v=edge[1];
    adj.get(u).add(v);
    adj.get(v).add(u);
  }
// we will be using dfs
  boolean vis[]=new boolean[n];
  boolean ans=helper(0,-1,n,adj,vis);
  //here now we have to handle the case of non connected components also, as tree are always connected
  for(int i=0;i<n;i++){
    if(!vis[i]) return false;
  }
 return !ans;
    }
}
