class Solution {
    public int lastStoneWeight(int[] stones) {
//we are using max heap here

        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int it:stones) pq.add(it);
       while(pq.size()>1){
       
       int num1=pq.poll();
       int num2=pq.poll();
       if(num1!=num2){
        pq.add(num1-num2);
       }
       }
       return pq.size()==0?0:pq.peek();
    }
}
