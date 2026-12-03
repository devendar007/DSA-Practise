class Solution {
    public int maxArea(int[] heights) {
        int max=0;
        int i=0;
        int j=heights.length-1;
        while(i<j){
            int left=heights[i];
            int right=heights[j];
            max=Math.max(max,(j-i)*Math.min(left,right));
            if(left<right){
               i++;
            }
            else{
                j--;
            }
        }
        return max;
    }
}
