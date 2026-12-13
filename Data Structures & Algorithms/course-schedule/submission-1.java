class Solution {
    public boolean canFinish(int n, int[][] prerequisites) {
        //this will be the last question for the day
        //we can solve this using topological sort easily , if there is any cyclic dependency here then we can't complete the course

      List<List<Integer>> adj=new ArrayList<>();
      for(int i=0;i<n;i++){
        adj.add(new ArrayList<>());
      }
      int indegree[]=new int[n];
  for(int i=0;i<prerequisites.length;i++){
    int u=prerequisites[i][0];
    int v=prerequisites[i][1];
    adj.get(u).add(v);
    indegree[v]++;
  }
  Queue<Integer> q=new LinkedList<>();
  for(int i=0;i<n;i++){
    if(indegree[i]==0) q.add(i);
  }
  while(q.size()!=0){
    int u=q.poll();
    for(int it:adj.get(u)){
        indegree[it]--;
        if(indegree[it]==0) q.add(it);
    }
  }
  for(int i=0;i<n;i++){
    if(indegree[i]!=0) return false;
  }
  return true;

    }
}
