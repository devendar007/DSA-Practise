class Solution {
    int drow[]={-1,0,1,0};
    int dcol[]={0,1,0,-1};
    public void helper(int r,int c,int heights[][],boolean vis[][]){
        vis[r][c]=true;
        for(int i=0;i<4;i++){
            int nrow=drow[i]+r;
            int ncol=dcol[i]+c;
            if(nrow>=0&&ncol>=0&&nrow<heights.length&&ncol<heights[0].length&&heights[nrow][ncol]>=heights[r][c]&&!vis[nrow][ncol]){
                helper(nrow,ncol,heights,vis);
            }
        }
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        //now we will change the approach , initial one was brute force,  i can led to high time complexity and sc
        //so what i will be doing is, start from ocean and will check whether any neighbor cell is exposing any water
        // if yes then we will be traversing further

        List<List<Integer>> ans=new ArrayList<>();
        int n=heights.length;
        int m=heights[0].length;
        boolean atlantic[][]=new boolean[n][m];
        boolean pacific[][]=new boolean[n][m];
        for(int i=0;i<n;i++){
        helper(i,0,heights,pacific);
        }
        for(int j=0;j<m;j++){
            helper(0,j,heights,pacific);
        }
  for(int i=0;i<n;i++){
        helper(i,m-1,heights,atlantic);
        }
        for(int j=0;j<m;j++){
            helper(n-1,j,heights,atlantic);
        }
  for(int i=0;i<n;i++){
    for(int j=0;j<m;j++){
        if(pacific[i][j]&&atlantic[i][j]){
            List<Integer> temp=new ArrayList<>();
            temp.add(i);
            temp.add(j);
            ans.add(temp);
        }
    }
  }
  return ans;
    }
}
