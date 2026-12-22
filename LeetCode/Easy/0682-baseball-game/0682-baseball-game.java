class Solution {
    public int calPoints(String[] operations) {
        int ans=0;
        Stack<Integer> st = new Stack<>();
        for(String s:operations){
            if(s.equals("C")){
                st.pop();
            }else if(!st.isEmpty() && s.equals("+")){
                int cur=st.pop();

                int nex=st.peek();
                st.push(cur);
                st.push(cur+nex);
            }else if(s.equals("D")){
                st.push(2*st.peek());
            }else{
                st.push(Integer.parseInt(s));
            }
        }
        while(!st.isEmpty()){
            ans+=st.pop();
        }
        return ans;
    }
}