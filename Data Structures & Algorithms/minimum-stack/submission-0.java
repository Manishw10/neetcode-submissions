class MinStack {
Stack<Integer> stk=new Stack<>();
    Stack<Integer> minStk=new Stack<>();

    public MinStack() {
        
    }
    
    public void push(int value) {
        stk.push(value);
        if(minStk.isEmpty() || value<=minStk.peek()){
            minStk.push(value);
        }
        
    }
    
    public void pop() {
        int temp=stk.pop();
        if(temp==minStk.peek()){
            minStk.pop();
        }
        
        
    }
    
    public int top() {
        return stk.peek();
        
    }
    
    public int getMin() {
        if(!minStk.isEmpty()){
            return minStk.peek();
        }
        else return -1;
    }
        
}
