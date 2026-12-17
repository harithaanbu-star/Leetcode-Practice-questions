class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> li = new ArrayList<>();
        generate(n , li,new StringBuilder(), 0,0);
        return li;
    }
    public void generate(int n , List<String>li , StringBuilder  s,int open , int close){
        if(close==n && open==n){
            li.add(String.valueOf(s));
            //s="";
            return ;
        }
        if(open<n){
            s.append('(');
            generate(n,li,s,open+1,close);
            s.deleteCharAt(s.length()-1);
        }
        if(open>close){
            s.append(')');
            generate(n,li,s,open,close+1);
            s.deleteCharAt(s.length()-1);
        }
    }
}