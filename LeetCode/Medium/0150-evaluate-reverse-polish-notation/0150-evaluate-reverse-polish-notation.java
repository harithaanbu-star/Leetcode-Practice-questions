class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st = new Stack<>();
        int ans=0;
        for(int i=0;i<tokens.length;i++){
            if(tokens[i].equals("+")){
                if(!st.isEmpty()){
                    int x= st.pop()+st.pop();
                    st.push(x);
                }
            }else if(tokens[i].equals("-")){
                if(!st.isEmpty()){
                    int x= st.pop();
                    int y=st.pop();
                    st.push(y-x);
                }
            }else if(tokens[i].equals("*")){
                if(!st.isEmpty()){
                    int x= st.pop()*st.pop();
                    st.push(x);
                }
            }else if(tokens[i].equals("/")){
                if(!st.isEmpty()){
                    int x= st.pop();
                    int y=st.pop();
                  //  System.out.println(" Divide "+x+" "+y);
                    st.push(y/x);
                }
            }else{
                st.push(Integer.parseInt(tokens[i]));
            }
        //System.out.println(st);

        }
        return st.peek();
    }
}