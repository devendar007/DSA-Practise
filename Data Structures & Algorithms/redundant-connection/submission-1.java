class Solution {
    public int find(int x,int parent[]){
        if(x==parent[x]){
            return x;
        }
        return parent[x]=find(parent[x],parent);
    }
    public boolean union(int u,int v,int parent[],int rank[]){
        int parent_u=find(u,parent);
        int parent_v=find(v,parent);
        if(parent_u==parent_v) return true;
       if(rank[parent_u]>rank[parent_v]){
         parent[parent_v]=parent_u;
       }else if(rank[parent_v]>rank[parent_u]){
        parent[parent_u]=parent_v;
       }else{
        parent[parent_v]=parent_u;
        rank[parent_v]++;
       }
       return false;
    }
    public int[] findRedundantConnection(int[][] edges) {
     //let's revise dsu first
     int n=edges.length+1;
     
      int rank[]=new int[n];
      int parent[]=new int[n];
      for(int i=0;i<n;i++) parent[i]=i;
      int ans[]=new int[2];
         for(int edge[]:edges){
            int u=edge[0];
            int v=edge[1];
            if(union(u,v,parent,rank)) return new int[]{u,v};
         }
         return new int[]{-1,-1};
    }
}
