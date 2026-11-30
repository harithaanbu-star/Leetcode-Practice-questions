class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals,(a,b)-> (a[0]-b[0]));
        List<int[]> li = new ArrayList<>();
        int st = intervals[0][0];
        int en = intervals[0][1];
        for(int i=0;i<intervals.length;i++){
            if(intervals[i][0]<=en){
                en =Math.max(en,intervals[i][1]);
            }else{
                li.add(new int[]{st,en});
                st=intervals[i][0];
                en=intervals[i][1];
            }
        }li.add(new int[]{st,en});
        int [][] fin = new int[li.size()][2];
        for(int i=0;i<li.size();i++){
            fin[i]=li.get(i);
        }
        return fin;
    }
}