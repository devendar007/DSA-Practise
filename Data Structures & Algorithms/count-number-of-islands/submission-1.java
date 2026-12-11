class Solution {
    int drow[]={-1,0,1,0};
    int dcol[]={0,1,0,-1};
    public void helper(int r,int c,char grid[][],boolean vis[][]){
        
        vis[r][c]=true;
        for(int i=0;i<4;i++){
            int nrow=drow[i]+r;
            int ncol=dcol[i]+c;
            if(nrow>=0&&ncol>=0&&nrow<grid.length&&ncol<grid[0].length&&!vis[nrow][ncol]&&grid[nrow][ncol]=='1'){
                helper(nrow,ncol,grid,vis);
            }
        }
    }
    public int numIslands(char[][] grid) {
        int count=0;
        int n=grid.length;
        int m=grid[0].length;
      boolean vis[][]=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1'&&!vis[i][j]){
                    helper(i,j,grid,vis);
                    count++;
                }
            }
        }
return count;
    }
}
