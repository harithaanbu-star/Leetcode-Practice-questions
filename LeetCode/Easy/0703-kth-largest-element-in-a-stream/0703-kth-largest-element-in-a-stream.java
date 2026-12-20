class KthLargest {
    int n;
    PriorityQueue<Integer> pq ;

    public KthLargest(int k, int[] nums) {
        pq= new PriorityQueue<>();
        n=k;
        for(int i=0;i<nums.length;i++){
            pq.offer(nums[i]);
            if(pq.size()>n){
                pq.poll();
            }
        } 
        
        //for(int )
    }
    
    public int add(int val) {
        pq.add(val);
        if(pq.size()>n){
            pq.poll();
        }
        return pq.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */