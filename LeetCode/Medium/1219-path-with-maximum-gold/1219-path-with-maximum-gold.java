class Solution {
    int max=0;
    public int getMaximumGold(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        
        int cur=0;
        boolean [][] visit = new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                max=Math.max(max, maxgold(grid,n,m,i,j,visit,cur));
            }
        }
        return max;
    }
    public int  maxgold(int[][] grid , int n,int m,int i,int j,boolean[][]visit,int cur){
        
        if( i>=n || j>=m || j<0 ||i<0 || visit[i][j]||grid[i][j]==0){
            return 0;

        }
        visit[i][j]=true;
        cur+=grid[i][j];
        int up = maxgold(grid,n,m,i-1,j,visit,cur);
        //cur-=grid[i][j];
        int down =maxgold(grid,n,m,i+1,j,visit,cur);
        int left =maxgold(grid,n,m,i,j-1,visit,cur);
        int right=maxgold(grid,n,m,i,j+1,visit,cur);
        int ans = Math.max(cur,Math.max(Math.max(up,down),Math.max(left,right)));
        visit[i][j]=false;
        
        return ans;
    }
    
}