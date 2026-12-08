class Solution {
    public int myAtoi(String s) {
       String ss = s.trim();
       long ans=0;
       StringBuilder sb = new StringBuilder(ss);
        boolean neg=false;
        if(sb.length()<1){
            return 0;
        }
       if(sb.charAt(0)=='-'){
        neg=true;
        sb=sb.deleteCharAt(0);
       }else if (sb.charAt(0)=='+'){
            sb=sb.deleteCharAt(0);
       }if(sb.length()<1){
            return 0;
        }
       //System.out.println(sb.charAt(0));
       for(int i=0;i<sb.length();i++){
        if(Character.isDigit(sb.charAt(i))){
        ans= ans*10 +(sb.charAt(i)-'0');
        if(neg && ans>-(long)Integer.MIN_VALUE){
            return Integer.MIN_VALUE;
        }else if (!neg && ans>Integer.MAX_VALUE){
            return Integer.MAX_VALUE;
        }
        //System.out.println(ans);
        }else{
        break;
       } 
       }
       if(neg){
        ans=-ans;
       }
       
       return (int) ans;
    }
}