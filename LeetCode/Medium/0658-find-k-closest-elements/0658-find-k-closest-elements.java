class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        List<Integer> li = new ArrayList<>();
        PriorityQueue<int[] > pq = new PriorityQueue<>((a,b)->{
            if(a[1]!=b[1]){
                return a[1]-b[1];
            }
            return a[0]-b[0];
        });
        for(int i=0;i<arr.length;i++){
            pq.offer(new int[]{arr[i],Math.abs(x-arr[i])});
        }
        for(int i=0;i<k;i++){
            li.add(pq.poll()[0]);
        }
        Collections.sort(li);
        return li;
    }
}