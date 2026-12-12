class Solution {
    public int orangesRotting(int[][] grid) {
        int max=0;
        int ct=0;
    Queue<int[]> q=new LinkedList<>();
    for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid[0].length;j++){
            if(grid[i][j]==1) ct++;
            if(grid[i][j]==2){
                q.add(new int[]{i,j,0});
            }
        }
    }
    int drow[]={-1,0,1,0};
    int dcol[]={0,1,0,-1};
    int ct2=0;
    while(q.size()!=0){

        int it[]=q.poll();
        int r=it[0];
        int c=it[1];
        int t=it[2];
     max=Math.max(max,t);
     for(int i=0;i<4;i++){
    int nrow=drow[i]+r;
    int ncol=dcol[i]+c;
    if(nrow>=0&&ncol>=0&&nrow<grid.length&&ncol<grid[0].length&&grid[nrow][ncol]==1){
        grid[nrow][ncol]=2;
        q.add(new int[]{nrow,ncol,t+1});
        ct2++;
    }
     }

    }
    return ct==ct2?max:-1;
    }
}
