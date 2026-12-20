class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(map.get(b),map.get(a)));
        for(int n :nums){
            map.put(n,map.getOrDefault(n,0)+1);
        }
        for(int v :map.keySet()){
            pq.offer(v);
        }
        int[] arr = new int[k];
        int l=0;
        for(int i=0;i<k&&l<k;i++){
            arr[l++]=pq.poll();
        }
        return arr;
    }
}