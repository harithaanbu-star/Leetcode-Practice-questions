class Solution {
    public int minDeletionSize(String[] strs) {
        int cnt=0;
        int n=strs.length;
        int m = strs[0].length();
        char [][] grid= new char[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                grid[i][j]=strs[i].charAt(j);
            }
        }
        //if(m==1)
        for(int i=0;i<m;i++){
            for(int j=1;j<n;j++){
                if(grid[j-1][i]>grid[j][i]){
                    cnt++;
                    break;
                }
            }
        }
        return cnt;
    }
}