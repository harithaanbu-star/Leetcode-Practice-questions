class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        for(int i:stones){
            pq.offer(i);
        }
        while(pq.size()>1){
            int cur=pq.poll()-pq.poll();
            if(cur!=0){
                pq.offer(cur);
            }
        }
        if(pq.isEmpty())return 0;
        return pq.poll();
    }
}