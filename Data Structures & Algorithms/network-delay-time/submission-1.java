class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
   PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
   int dist[]=new int[n+1];
   Arrays.fill(dist,(int)1e9);
   List<List<int[]>> adj=new ArrayList<>();
   for(int i=0;i<=n;i++) adj.add(new ArrayList<>());
   for(int time[]:times){
    adj.get(time[0]).add(new int[]{time[1],time[2]});
   }
   pq.add(new int[]{k,0});
   dist[k]=0;
   while(pq.size()!=0){
    int pair[]=pq.poll();
    int node=pair[0];
    int time=pair[1];
    for(int it[]:adj.get(node)){
      int v=it[0];
      int t=it[1];
      if(dist[v]>(t+dist[node])){
        dist[v]=t+dist[node];
        pq.add(new int[]{v,dist[v]});
      }
    }
   }
   int max=0;
   for(int i=1;i<=n;i++) {
    max=Math.max(max,dist[i]);
   }
   return max==(int)1e9?-1:max;
    }
}
