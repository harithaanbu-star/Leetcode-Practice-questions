class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[] [] ans= new int[k][2];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->{
            long d1=(long)a[0]*a[0]+(long)a[1]*a[1];
            long d2=(long)b[0]*b[0]+(long)b[1]*b[1];
            return Long.compare(d1,d2);
        });
        for(int[] i:points){
            pq.offer(i);
        }
        int ind=0;
        for(int i=0;i<k&& !pq.isEmpty();i++){
            ans[ind++]=pq.poll();
        }
        return ans;
    }
}