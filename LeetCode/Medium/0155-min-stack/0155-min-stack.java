class MinStack {
    Stack<Integer> st ;
    Stack<Integer> minst;
    public MinStack() {
        st = new Stack<>();
        minst= new Stack<>();
    }
    
    public void push(int value) {
        if(minst.isEmpty() || minst.peek()>=value){
            minst.push(value);
        }
        st.push(value);
        // System.out.println("minstack "+ minst);
        // System.out.println("Stack "+ minst);
    }
    
    public void pop() {
        // System.out.println("minstack before deleting "+ minst);
        // System.out.println("Stack before deleting"+ minst);
        if(st.peek().equals(minst.peek())){
            minst.pop();
        }
        st.pop();
        // System.out.println("minstack after deleting "+ minst);
        // System.out.println("Stack after deleting"+ minst);
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minst.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */