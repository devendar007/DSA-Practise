class MinStack {
   Stack<Integer> st=new Stack<>();
   Stack<Integer> min=new Stack<>();
    public MinStack() {
        
    }
    
    public void push(int val) {
        st.push(val);
        if(min.size()==0||min.peek()>=val){
            min.push(val);
        }
    }
    
    public void pop() {
        int num=st.pop();
        if(min.peek()==num){
            min.pop();
        }
        
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return min.peek();
    }
}
