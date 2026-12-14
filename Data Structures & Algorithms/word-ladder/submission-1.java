class pair{
    String s;
    int count;
    pair(String s,int count){
        this.s=s;
        this.count=count;
    }
}
class Solution {

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        //last question of the dayyy
       //we will be using priorityQueue for minimum retrieval
       PriorityQueue<pair> pq=new PriorityQueue<>((a,b)->Integer.compare(a.count,b.count)); 
   wordList.remove(beginWord);
   pq.add(new pair(beginWord,1));
   while(pq.size()!=0){
    pair p=pq.poll();
    String s=p.s;

    int count =p.count;
    if(s.equals(endWord)) return count;
    for(int i=0;i<s.length();i++){
    for(char ch='a';ch<='z';ch++){
     char it[]=s.toCharArray();
     it[i]=ch;
     String t=new String(it);
     if(wordList.contains(t)){
         wordList.remove(t);
        pq.add(new pair(t,count+1));
     }
    }}
   }
   return 0;
       
    }
}
