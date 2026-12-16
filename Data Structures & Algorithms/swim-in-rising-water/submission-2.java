class Solution {
    public int swimInWater(int[][] grid) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[2],b[2]));
        //we can do one optimization here
        boolean vis[][]=new boolean[grid.length][grid[0].length];
        vis[0][0]=true;
        pq.add(new int[]{0,0,grid[0][0]});
        int drow[]={-1,0,1,0};
        int dcol[]={0,1,0,-1};
        while(pq.size()!=0){
            int it[]=pq.poll();
            int r=it[0];
            int c=it[1];
            int time=it[2];
            vis[r][c]=true;
            if(r==grid.length-1&&c==grid[0].length-1) return time;
            for(int i=0;i<4;i++){
                int nrow=drow[i]+r;
                int ncol=dcol[i]+c;
                if(nrow>=0&&ncol>=0&&nrow<grid.length&&ncol<grid[0].length&&!vis[nrow][ncol]){
              pq.add(new int[]{nrow,ncol,Math.max(time,grid[nrow][ncol])});
                     vis[nrow][ncol]=true;

                }
            }
        }
        return -1;
    }
}
