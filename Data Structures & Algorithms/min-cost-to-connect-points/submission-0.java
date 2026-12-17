class Solution {
    public int minCostConnectPoints(int[][] points) {
        //basically the intution behind my approach is: i will connect one point with each point any edge with least weight will be picked first
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        List<List<int[]>> adj=new ArrayList<>();

        int n=points.length;
        for(int i=0;i<n;i++) adj.add(new ArrayList<>());
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                int x1=points[i][0];
                int x2=points[i][1];
                int y1=points[j][0];
                int y2=points[j][1];
                int dist=Math.abs(x1-y1)+Math.abs(x2-y2);
                adj.get(i).add(new int[]{j,dist});
                adj.get(j).add(new int[]{i,dist});
            }
        }
        pq.add(new int[]{0,0});
        int total=0;
        boolean vis[]=new boolean[n];
        while(pq.size()!=0){
            int it[]=pq.poll();
            int node=it[0];
            int w=it[1];
            if(vis[node]) continue;
            vis[node]=true;
            total+=w;
            for(int neighbor[]:adj.get(node)){
                int n2=neighbor[0];
                int w2=neighbor[1];
                if(!vis[n2]){
               pq.add(new int[]{n2,w2});
                }
            }
        }
        return total;
    }
}
