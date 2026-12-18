class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
     Queue<int[]> pq=new LinkedList<>();
     pq.add(new int[]{src,0});
     List<List<int[]>> adj=new ArrayList<>();
     //optimized version
     int dist[]=new int[n];
     Arrays.fill(dist,(int)1e9);
     for(int i=0;i<n;i++) adj.add(new ArrayList<>());
     for(int flight[]:flights){
        int u=flight[0];
        int v=flight[1];
        int w=flight[2];
        adj.get(u).add(new int[]{v,w});
     }
     int j=0;
    
     dist[src]=0;
     while(pq.size()!=0){

     int size=pq.size();
      if(j>k) break;
     for(int i=0;i<size;i++){
        int arr[]=pq.poll();
        int node=arr[0];
        int w=arr[1];
        
        for(int it[]:adj.get(node)){
           if(w+it[1]<dist[it[0]]){
            pq.add(new int[]{it[0],w+it[1]});
            dist[it[0]]=w+it[1];
           }
        }
     }

    
     j++;
     }
     return dist[dst]==(int)1e9?-1:dist[dst];

    }
}
