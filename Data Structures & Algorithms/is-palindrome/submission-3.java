class Solution {
    public boolean isPalindrome(String s) {
        int i=0;
        int j=s.length()-1;
        while(i<j){
            char st=s.charAt(i);
            char end=s.charAt(j);
         if(!Character.isLetterOrDigit(st)){
            i++;
            continue;
         }
         if(!Character.isLetterOrDigit(end)){
            j--;
            continue;
         }

         if(Character.toUpperCase(st)!=Character.toUpperCase(end)) return false;
         i++;
         j--;
        }
        return true;
    }
}
