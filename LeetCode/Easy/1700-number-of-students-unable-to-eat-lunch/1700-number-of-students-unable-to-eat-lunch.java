class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        Queue<Integer> q = new LinkedList<>();
        int i=0;
        for(int s :students){
            q.offer(s);
        }
        int cnt=0;
        while(!q.isEmpty()){
            if(q.peek()==sandwiches[i]){
                q.poll();
                i++;
                cnt=0;
            }else{
                q.offer(q.poll());
                cnt++;
            }
            if(cnt==q.size()){
                return q.size();
            }

        }
        return q.size();
    }
}