class Solution {
    public String removeDuplicates(String s, int k) {
        Stack<Character> st = new Stack<>();
        Stack<Integer> cnt=new Stack<>();

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(!cnt.isEmpty()  && st.peek()==ch){
                cnt.push(cnt.pop()+1);
            }else{
                cnt.push(1);
            }
            st.push(ch);
            if(cnt.peek()==k){
                cnt.pop();
                for(int j=0;j<k;j++){
                    st.pop();
                }
            }
            
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}