class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> li = new ArrayList<>();
        HashMap<String,List<String>> map = new HashMap<>();

        for(int i=0;i<strs.length;i++){
            String s = strs[i];
            int[] fre = new int[26];
            for(int j=0;j<s.length();j++){
                fre[s.charAt(j)-'a']++;
            }
            String ss= "";
            for(int l=0;l<26;l++){
                if(fre[l]!=0){
                    ss+=(char) ('a'+l);
                    ss+=fre[l];
                }
            }
            if(map.containsKey(ss))
            map.get(ss).add(s);
            else{
                map.put(ss,new ArrayList<>());
                map.get(ss).add(s);
            }
        }
        for(List ll: map.values()){
            li.add(ll);
        }
        return li;
    }
}