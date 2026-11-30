class Solution {
    public int lengthOfLongestSubstring(String s) {
        int st=0;
        int e=0;
        int len=0;
        ArrayList<Character> list = new ArrayList<>();
        while(e<s.length()){
            while(list.contains(s.charAt(e))){
                list.remove(Character.valueOf(s.charAt(st)));
                //list.add(s.charAt(e));
                st++;
            }
            if(!list.contains(s.charAt(e))){
                list.add(s.charAt(e));
               
            }
            
             len=Math.max(len,e-st+1);
            e++;
        }
        return len;
    }
}