class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i=0;
        int j=0;
        int n=s.length();
        int max=0;
        Set<Character> st=new HashSet<>();
        while(j<n){
            char ch=s.charAt(j);
         while(st.contains(ch)){
          char chh=s.charAt(i);
          st.remove(chh);
          i++;
         }
         st.add(ch);
        max=Math.max(max,j-i+1);
        j++;
        }
        return max;

    }
}
