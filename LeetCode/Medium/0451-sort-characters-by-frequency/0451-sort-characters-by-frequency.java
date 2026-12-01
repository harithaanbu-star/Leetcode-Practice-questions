class Solution {
    public String frequencySort(String s) {
        LinkedHashMap<Character ,Integer> map = new LinkedHashMap<>();
        for(int i=0;i<s.length();i++){
            char ch  =  s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        ArrayList<Map.Entry<Character,Integer> > li = new ArrayList<>(map.entrySet());
        Collections.sort(li, (a,b)->(b.getValue()-a.getValue()));
        String ans = "";
        for(Map.Entry<Character,Integer> m: li){
            for(int i=0;i<m.getValue();i++){
                ans+=m.getKey();
            }
        }
        return ans;
    }
}