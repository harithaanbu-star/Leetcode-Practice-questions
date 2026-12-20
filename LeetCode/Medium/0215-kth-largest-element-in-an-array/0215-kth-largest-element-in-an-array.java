class Solution {
    public int findKthLargest(int[] nums, int k) {
        int n=nums.length;
        int ans=0;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->Integer.compare(b,a));
        for(int x:nums){
            pq.offer(x);
        }
        for(int i=0;i<k;i++){
            ans =pq.poll();
        }
        return ans;
    }
}