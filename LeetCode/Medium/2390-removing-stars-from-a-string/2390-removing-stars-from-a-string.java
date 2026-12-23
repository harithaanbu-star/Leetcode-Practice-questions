class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<>();
        for(char c : s.toCharArray()){
            if(c!='*'){
                st.push(c);
                sb.append(c);
            }else{
                st.pop();
                sb.deleteCharAt(st.size());
            }
        }
        return sb.toString();
    }
}