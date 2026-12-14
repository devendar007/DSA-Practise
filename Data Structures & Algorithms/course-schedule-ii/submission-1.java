class Solution {
    public int[] findOrder(int n, int[][] nums) {
        //we will be using kahn's algorithm here
        //firstly we will store the edges in the arraylist
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        int indegree[]=new int[n];
        for(int i=0;i<nums.length;i++){
        int v=nums[i][0];
        int u=nums[i][1];
        adj.get(u).add(v);
        indegree[v]++;
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<n;i++){
            if(indegree[i]==0) q.add(i);
        }
        int[]ans=new int[n];
        int i=0;
        while(q.size()!=0){
            int u=q.poll();
            ans[i++]=u;
        for(int it:adj.get(u)){
            indegree[it]--;
            if(indegree[it]==0) q.add(it);
        }
        }
    return i==n?ans:new int[]{};
    }
}
