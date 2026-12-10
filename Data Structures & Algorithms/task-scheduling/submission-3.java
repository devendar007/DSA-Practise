class Solution {
    public int leastInterval(char[] tasks, int n) {
        //1- in one cpu single cycle we can complete one task
        //2-order is not required
       //the approach i am thinking is:
       //firstly i will create map , and there i will store frequency of elements
       //after that i will be using queue here to pick all elements exactly once
       //okay so i got the intution, we will use max heap here so that maximum frequency element should be in first and we will get correct result 
       Map<Character,Integer> mp=new HashMap<>();
       for(int i=0;i<tasks.length;i++){
         mp.put(tasks[i],mp.getOrDefault(tasks[i],0)+1);
       }
       PriorityQueue<Integer> q=new PriorityQueue<>(Collections.reverseOrder());
       for(Map.Entry<Character,Integer> entry:mp.entrySet()){
        // System.out.println(entry.getValue());
        q.add(entry.getValue());
       }
       int count=0;
      while(q.size()>=1){
  int size=q.size();
  
  int t=0;
  List<Integer> temp=new ArrayList<>();
  for(int i=0;i<size;i++){
   int freq=q.poll();
     freq--;
  temp.add(freq);
    // System.out.println("freq"+freq);
      if(t==n) break;
     t++;
    
      }
      for(int it:temp){
        if(it!=0)
 q.add(it);
      }
      if(q.size()==0) {
    //    System.out.println(size+"size");
        count+=size;}
      else{
        // System.out.println(n+1);
        count+=n+1;
      }
      }
      return count;
    }
}
