class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(String s : words){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        List<Map.Entry<String,Integer>> li = new ArrayList<>(map.entrySet());
        Collections.sort(li,(a,b)->{
            if(a.getValue()!=b.getValue())
                return b.getValue()-a.getValue();
            return a.getKey().compareTo(b.getKey());
            });
        List<String> ans = new ArrayList<>();
        //int i=0;
        for(int i=0;i<k;i++){
            ans.add(li.get(i).getKey());
        }
        return ans;
    }
}