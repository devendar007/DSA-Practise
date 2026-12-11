class Solution {
    int drow[]={-1,0,1,0};
    int dcol[]={0,1,0,-1};
    public int helper(int r,int c,int grid[][],boolean vis[][]){
        vis[r][c]=true;
        int count=1;
        for(int i=0;i<4;i++){
            int nrow=drow[i]+r;
            int ncol=dcol[i]+c;
            if(nrow>=0&&ncol>=0&&nrow<grid.length&&ncol<grid[0].length&&grid[nrow][ncol]==1&&!vis[nrow][ncol]){
            count+=helper(nrow,ncol,grid,vis);
            }
        }
        return count;
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        boolean vis[][]=new boolean[n][m];
        int max=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
          if(grid[i][j]==1&&!vis[i][j]){
            max=Math.max(max,helper(i,j,grid,vis));
          }
            }
        }
        return max;
    }
}
