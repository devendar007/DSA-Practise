class Solution {
    public int[] dailyTemperatures(int[] temp) {
      int ans[]=new int[temp.length];
      Stack<Integer> st=new Stack<>();
      for(int i=temp.length-1;i>=0;i--){
        while(st.size()>0&&temp[st.peek()]<=temp[i]){
            st.pop();
        }
        if(st.size()==0) ans[i]=0;
        else ans[i]=st.peek()-i;
        st.add(i);
      }
      return ans;
    }
}
