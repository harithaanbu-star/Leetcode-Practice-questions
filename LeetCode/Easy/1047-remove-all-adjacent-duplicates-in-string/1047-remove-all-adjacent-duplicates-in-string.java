class Solution {
    public String removeDuplicates(String s) {
        StringBuilder ans =new StringBuilder();
        Stack<Character> st = new Stack<>();
        for(char c:s.toCharArray()){
            if(!st.isEmpty()){
                if(st.peek()==c){
                    st.pop();
                }else{
                    st.push(c);
                }
            }else{
                st.push(c);
            }
            
        }
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        return ans.reverse().toString();
    }
}