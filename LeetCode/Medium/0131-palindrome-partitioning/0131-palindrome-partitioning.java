class Solution {
    public List<List<String>> partition(String s) {
        
        List<List<String>> list = new ArrayList<>();

        part(s,list,new ArrayList(),0);
        return list;
    }
    public void part(String s ,List<List<String>> list , List<String> li ,int i){
        if(i==s.length()){
            list.add(new ArrayList<>(li));
            return ;
        }
        for(int j=i;j<s.length();j++){
            String sub= s.substring(i,j+1);
            if(palin(sub)){
                li.add(sub);
                 part(s,list,li,j+1);
            li.remove(li.size()-1);
            }
           
        }

    }
    public boolean palin(String ss ){
        int i=0,j=ss.length()-1;
        while(i<=j){
            if(ss.charAt(i)!=ss.charAt(j)){
                return false;
            }
            i++;j--;
        }
        return true;
    }
}