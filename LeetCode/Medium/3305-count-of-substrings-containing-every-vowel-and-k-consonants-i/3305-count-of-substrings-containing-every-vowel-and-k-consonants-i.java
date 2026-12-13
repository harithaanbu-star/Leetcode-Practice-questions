class Solution {
    public int countOfSubstrings(String word, int k) {
    //    class Solution {
    // public long countOfSubstrings(String word, int k) {
        List<Character> vow = new ArrayList<>(Arrays.asList('a','e','i','o','u'));
        //HashMap<Character,Integer> map = new HashMap<>();
        
        int ans=0;
        int n=word.length();
        for(int i=0;i<n;i++){
            HashSet<Character> set = new HashSet<>();
            int cons=0;
            for(int j=i;j<n;j++){
                char ch = word.charAt(j);
                if(vow.contains(ch)){
                    set.add(ch);
                }else{
                    cons++;
                }
                if(set.size()==5 && cons==k){
                    ans++;
                }
            }
        }
        return ans;
    }
}
