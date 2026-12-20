class Solution {
    public String[] findRelativeRanks(int[] score) {
        HashMap<Integer,String> map = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int x:score){
            pq.offer(x);
        }
        if(pq.size()>0){
        map.put(pq.poll(),"Gold Medal");
        }
        if(pq.size()>0){
        map.put(pq.poll(),"Silver Medal");}
        if(pq.size()>0){
        map.put(pq.poll(),"Bronze Medal");}
        int l=4;
        while(pq.size()>=1){
            map.put(pq.poll(),String.valueOf(l++));
        }
        String[] ans = new String[score.length];
        int i=0;
        for(int x : score){
           ans[i++]=map.get(x);
        }
        return ans;
    }
}