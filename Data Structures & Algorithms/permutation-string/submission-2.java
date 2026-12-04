class Solution {
    public boolean equals(int n1[],int n2[]){
        for(int i=0;i<26;i++){
            if(n1[i]!=n2[i]) return false; 
        }
        return true;
    }
    public boolean checkInclusion(String s1, String s2) {
        int n1=s1.length();
        int n2=s2.length();
        if(n1>n2) return false;
        //brute force is easy , but that will increase the complexity of the code, need to think of better approach
    
     int num1[]=new int[26];
     int num2[]=new int[26];
     for(int i=0;i<n1;i++){
      num1[s1.charAt(i)-'a']++;
      num2[s2.charAt(i)-'a']++;
     }
     //o(n2*26)
     int i=0;
     int j=n1-1;
       
      while(j<n2){
   if(equals(num1,num2)) return true;
   num2[s2.charAt(i)-'a']--;
   i++;
  j++;
  if(j<n2)
   num2[s2.charAt(j)-'a']++;
     

     }


        return false;
    }
}
