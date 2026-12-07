class Solution {
    public int lengthOfLongestSubstring(String s) {
        List<Character> li = new ArrayList<>();
        int st =0;
        int en=0;
        int max= 0;
        int n=s.length();
        while(en<n){
            char ch =s.charAt(en);
            
           
            while(li.contains(s.charAt(en))){
                li.remove(Character.valueOf(s.charAt(st)));
                st++;
            }
            li.add(ch);
             max=Math.max(max,en-st+1);
            en++;
        }return max;
    }
}