class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        List<String> li1 = new ArrayList(Arrays.asList(s1.split(" ")));
        List<String> li2 = new ArrayList(Arrays.asList(s2.split(" ")));
        HashMap<String,Integer> map = new HashMap<>();

        for(String s : li1){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s : li2){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        li1.clear();
        for(String ss : map.keySet()){
            if(map.get(ss)==1){
                li1.add(ss);
            }
        }
        String[] arr = new String[li1.size()];
        for(int i=0;i<li1.size();i++){
            arr[i]=li1.get(i);
        }
        return arr;
    }
}