class Solution {
    public String simplifyPath(String path) {
        String [] arr = path.split("/");
        Stack<String> st = new Stack<>();
        for(String s: arr){
            if(s.equals("")|| s.equals(".")){
                continue;
            }else if(s.equals("..")){
                
                if(!st.isEmpty())st.pop();
            }else{
                st.push(s);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(String sss:st){
            sb.append("/");
            sb.append(sss);
        }
        if(st.size()==0){
            return "/";
        }
        return sb.toString();
    }
}