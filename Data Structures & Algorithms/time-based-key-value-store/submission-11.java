class pair{
    String value;
    int ts;
    pair(String value,int ts){
        this.value=value;
        this.ts=ts;
    }
}
class TimeMap {
//All the timestamps of set are strictly increasing.     this is the important constraint here
Map<String,List<pair>> mp;
    public TimeMap() {
      mp=new HashMap<>();

    }
    
    public void set(String key, String value, int timestamp) {
        mp.putIfAbsent(key,new ArrayList<>());
        mp.get(key).add(new pair(value,timestamp));
    }
    
    public String get(String key, int timestamp) {
        List<pair> p=mp.get(key);
        int st=0;
        if(p==null) return "";
        int end=p.size()-1;
        String ans="";
      while(st<=end){
        int mid=st+(end-st)/2;
        int ts=p.get(mid).ts;
        if(ts<=timestamp){
            ans=p.get(mid).value;
            st=mid+1;
        }else{
            end=mid-1;
        }
      }
      return ans;
    }
}
