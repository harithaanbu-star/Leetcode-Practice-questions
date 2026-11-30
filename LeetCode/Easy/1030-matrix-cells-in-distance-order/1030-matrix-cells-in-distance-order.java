class Solution {
    public int[][] allCellsDistOrder(int rows, int cols, int r, int c) {
        List<List<Integer>> lis = new ArrayList<>();
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                int dis= Math.abs(i-r)+Math.abs(j-c);
                lis.add(new ArrayList(Arrays.asList(i,j,dis)));
            }
        }
        Collections.sort(lis, (a,b)-> a.get(2)-b.get(2));
        System.out.println(lis);
        int[][] ans = new int[rows*cols][2];
        for(int i=0;i<ans.length;i++){
            ans[i][0]=lis.get(i).get(0);
            ans[i][1]=lis.get(i).get(1);
        }
        return ans;
    }
}