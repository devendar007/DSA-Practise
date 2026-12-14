class Solution {
    public void helper(int node,List<List<Integer>> adj,boolean vis[]){
        vis[node]=true;
        for(int it:adj.get(node)){
        if(!vis[it]){
            helper(it,adj,vis);
        }
        }
    }
    public int countComponents(int n, int[][] edges) {
     //we will solve it using dfs
     List<List<Integer>> adj=new ArrayList<>();
     for(int i=0;i<n;i++){
        adj.add(new ArrayList<>());
     }
     for(int edge[]:edges){
        int u=edge[0];
        int v=edge[1];
        adj.get(u).add(v);
        adj.get(v).add(u);
     }
     int count=0;
     boolean vis[]=new boolean[n];
     for(int i=0;i<n;i++){
      if(!vis[i]){
        count++;
        helper(i,adj,vis);
      }
     }
     return count;
    }
}
