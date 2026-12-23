class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int [][] arr = new int[n][2];
        for(int i=0;i<n;i++){
            arr[i]=new int[]{position[i],speed[i]};
        }
        Arrays.sort(arr,(a,b)->Integer.compare(b[0],a[0]));
        Stack<Double> st = new Stack<>();
        for(int i=0;i<n;i++){
            double tar =(double)(target-arr[i][0])/arr[i][1];
            if(st.isEmpty() || st.peek()<tar){
                st.push(tar);
            }
        }
        return st.size();
    }
}