class Solution {
    public void helper(String s,Map<String,PriorityQueue<String>> mp,List<String> ans,int count){
        
        PriorityQueue<String> pq=mp.get(s);
        while(pq!=null&&pq.size()!=0){
            String to=pq.poll();
            helper(to,mp,ans,count);
        }
    ans.addFirst(s);
      
    
    }
    public List<String> findItinerary(List<List<String>> tickets) {
      Map<String,PriorityQueue<String>> mp=new HashMap<>();
     //firstly we will be using simple dfs and then after that we will optimize it
     //tomorrow i will do it's optimized version
     for(List<String> ticket:tickets){
        String from=ticket.get(0);
        String to=ticket.get(1);
        if(!mp.containsKey(from)){
            mp.put(from,new PriorityQueue<>());
        }
        mp.get(from).add(to);
     }
     
     List<String> ans=new ArrayList<>();
     helper("JFK",mp,ans,tickets.size()+1);
     return ans;
    }
}
