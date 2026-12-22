class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> ss= new Stack<>();
        Stack<Character> st = new Stack<>();
        
        for(Character i:s.toCharArray()){
            if(i =='#' ) {if(!ss.isEmpty()){
                ss.pop();}
            }else{
                ss.push(i);
            }
        }
        for(Character i:t.toCharArray()){
            if(i =='#' ){if( !st.isEmpty()){
                st.pop();}
            }else{
                st.push(i);
            }
        }

        if(st.equals(ss))return true;
        return false;
    }
}