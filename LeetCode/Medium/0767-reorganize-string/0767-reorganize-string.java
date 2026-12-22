class Solution {
    public String reorganizeString(String s) {
        HashMap<Character ,Integer> map = new HashMap<>();
        for(char c:s.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a,b)->(map.get(b)-map.get(a)));
        
        for(char ch : map.keySet()){
            pq.offer(ch);
        }
        StringBuilder sb = new StringBuilder();
        char prev='#';

        while(!pq.isEmpty()){
            char cur =pq.poll();
            sb.append(cur);
            if(prev!='#'){
                if(map.get(prev)>0)
                pq.offer(prev);
            }
            map.put(cur,map.getOrDefault(cur,0)-1);
            prev=cur;
        }
        if(sb.length()==s.length()){
            return sb.toString();
        }
        return "";
    }
}