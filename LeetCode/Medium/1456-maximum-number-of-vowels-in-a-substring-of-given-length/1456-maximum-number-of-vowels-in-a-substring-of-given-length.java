class Solution {
    public int maxVowels(String s, int k) {
        int st=0;
        int en=k;
        int cnt=0;
        int maxcnt=0;
        List<Character> li = new ArrayList<>(Arrays.asList('a','e','i','o','u'));
        for(int i=0;i<k;i++){
            if(li.contains(s.charAt(i))){
                cnt++;
            }
            maxcnt=Math.max(cnt,maxcnt);

        }
        while(en<s.length()){
            if(li.contains(s.charAt(st))){
                cnt--;
            }if(li.contains(s.charAt(en))){
                cnt++;
            }
            st++;
            en++;
            maxcnt=Math.max(cnt,maxcnt);
        }
        return maxcnt;
    }
}