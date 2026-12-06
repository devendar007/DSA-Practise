class Solution {
    public int largestRectangleArea(int[] heights) {
        //we will find nse and pse
        int nse[]=new int[heights.length];
        int pse[]=new int[heights.length];
       int n=heights.length;
       
       Stack<Integer> st=new Stack<>();
       for(int i=n-1;i>=0;i--){
        while(st.size()>0&&heights[st.peek()]>=heights[i]){
            st.pop();
        }
        if(st.size()==0) nse[i]=n;
        else nse[i]=st.peek();
        st.add(i);
       }
       //now finding pse
       Stack<Integer> st2=new Stack<>();
       for(int i=0;i<n;i++){
        while(st2.size()>0&&heights[st2.peek()]>=heights[i]) st2.pop();
        if(st2.size()==0) pse[i]=-1;
        else pse[i]=st2.peek();
        st2.add(i);
       }
       int ans=0;
       for(int i=0;i<n;i++){
        ans=Math.max(ans,heights[i]*(nse[i]-pse[i]-1));
       }
       return ans;
    }
}
