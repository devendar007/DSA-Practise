class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String op=tokens[i];
            if(op.equals("+")){
                int num2=st.pop();
                int num1=st.pop();
                int num=num1+num2;
                st.add(num);
            }else  if(op.equals("-")){
                int num2=st.pop();
                int num1=st.pop();
                int num=num1-num2;
                st.add(num);
            }else  if(op.equals("*")){
                int num2=st.pop();
                int num1=st.pop();
                int num=num1*num2;
                st.add(num);
            }
            else  if(op.equals("/")){
                int num2=st.pop();
                int num1=st.pop();
                int num=num1/num2;
                st.add(num);
            }
            else{
                int num=Integer.parseInt(op);
                st.add(num);
            }
            

        }
        return st.peek();
    }
}
