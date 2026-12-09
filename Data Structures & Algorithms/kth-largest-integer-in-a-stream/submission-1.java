class KthLargest {
    int k;
    PriorityQueue<Integer> pq=new PriorityQueue<>();

    public KthLargest(int k, int[] nums) {
        for(int it:nums){
            pq.add(it);
        }
        this.k=k;
     
    }
    
    public int add(int val) {
        pq.add(val);
        List<Integer> temp=new ArrayList<>();
      while(pq.size()!=k){
        temp.add(pq.poll());
      }
      int ans=pq.peek();
      for(int it:temp){
        pq.add(it);
      }
      return ans;
    }
}
