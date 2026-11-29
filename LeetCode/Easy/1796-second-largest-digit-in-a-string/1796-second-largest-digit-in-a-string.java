class Solution {
    public int secondHighest(String s) {
        int lar=Integer.MIN_VALUE;
        int sec =Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            char ch =s.charAt(i);
            if(Character.isDigit(ch)){
                int x= ch-'0';
                if(x>lar ){
                    sec=lar;
                    lar=x;
                }else if(x<lar && x>sec){
                    sec=x;
                }
            }
        }
        return sec==Integer.MIN_VALUE ? -1 :sec;
    }
}