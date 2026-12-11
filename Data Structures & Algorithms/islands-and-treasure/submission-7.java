class tuple{
    int r;
    int c;
    int dist;
    tuple(int r,int c,int dist){
        this.r=r;
        this.c=c;
        this.dist=dist;
    }
}
class Solution {
    public void islandsAndTreasure(int[][] grid) {
        //here priorityQueue will be beneficial , to find nearest. treasure
        PriorityQueue<tuple> pq=new PriorityQueue<>((a,b)->Integer.compare(a.dist,b.dist));
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==0) pq.add(new tuple(i,j,0));
            }
        }
        int drow[]={-1,0,1,0};
        int dcol[]={0,1,0,-1};
        
        while(pq.size()!=0){
            tuple t=pq.poll();
            int r=t.r;
            int c=t.c;
            int dist=t.dist;
          
            for(int i=0;i<4;i++){
                int nrow=drow[i]+r;
                int ncol=dcol[i]+c;
                if(nrow>=0&&ncol>=0&&nrow<grid.length&&ncol<grid[0].length&&grid[nrow][ncol]==2147483647){
                   grid[nrow][ncol]=dist+1;
                    pq.add(new tuple(nrow,ncol,dist+1));
                }
            }
        }
    }
}
