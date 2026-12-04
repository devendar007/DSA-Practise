class Solution {
    public String minWindow(String s, String t) {
       int total=t.length();
       int n=s.length();
       Map<Character,Integer> mp=new HashMap<>();
       for(int i=0;i<total;i++){
        char ch=t.charAt(i);
        mp.put(ch,mp.getOrDefault(ch,0)+1);
       } 
       int i=0;
       int j=0;
       int st=-1;
       int len=(int)1e9;
       while(j<s.length()){
        char ch=s.charAt(j);
        if(mp.containsKey(ch)){
         mp.put(ch,mp.get(ch)-1);
         if(mp.get(ch)>=0){
            total--;
         }
        }
        while(total==0){

            if((j-i+1)<len){
                st=i;
                len=j-i+1;
            }
            char chh=s.charAt(i);
            if(mp.containsKey(chh)){
                 mp.put(chh,mp.get(chh)+1);
            if(mp.get(chh)>0){
                total++;
            }}
            i++;
        }
        j++;
       }
       return st==-1?"":s.substring(st,st+len);
    }
}
