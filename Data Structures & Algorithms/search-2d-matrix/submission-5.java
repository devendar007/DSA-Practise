class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int st=0;
        int n=matrix.length;
        int m=matrix[0].length;
        int end=n*m-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            int row=mid/m;
            int col=mid%m;
            int  num=matrix[row][col];
            if(num==target) return true;
            else if(num>target){
                end=mid-1;
            }
            else st=mid+1;
        }
        return false;
    }
}
