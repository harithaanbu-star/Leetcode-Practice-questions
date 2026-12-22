class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();
        for(int i=0;i<num.length();i++){
            while(k>0 && !st.isEmpty()&& st.peek()>num.charAt(i)){
                st.pop();
                k--;
            }
            st.push(num.charAt(i));
        }
        while(k>0){
            st.pop();k--;
        }
        StringBuilder  ans = new StringBuilder() ;
        int x=st.size();
        for(int i=0;i<x;i++){
            ans.append(st.pop());
        }
        ans=ans.reverse();
        String fin = ans.toString();
        fin=fin.replaceFirst("^0+","");
        if(fin.length()==0) return "0";
        return fin;
    }
}