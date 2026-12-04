class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> mp=new HashMap<>();
        int i=0;
        int j=0;
        int n=s.length();
        int max=0;
        while(j<n){
            char ch=s.charAt(j);
            mp.put(ch,mp.getOrDefault(ch,0)+1);
            int mx=Collections.max(mp.values());
            while((j-i+1-mx)>k){
                char chh=s.charAt(i);
                mp.put(chh,mp.get(chh)-1);
                mx=Collections.max(mp.values());
              i++;
            }
            max=Math.max(max,j-i+1);
            j++;
        }
        return max;
    }
}
