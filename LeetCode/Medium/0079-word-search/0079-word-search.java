class Solution {
    public boolean exist(char[][] board, String word) {
        int n=board.length;
        int m=board[0].length;
        boolean[][] visit= new boolean[n][m];
        boolean[] found={false};
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                check(board,word,visit,n,m,i,j,0,found);
            }
        }
        
        return found[0];
    }
    public void check(char[][] board,String word , boolean[][] visit,int n ,int m, int r, int c,int i,boolean[] found){
        if(found[0]) return;
        if(i== word.length()){
            found[0]=true;
            return;
        }
        if(r>=n|| c>=m || r<0 || c<0 || board[r][c]!=word.charAt(i)|| visit[r][c]){
            return;
        }
        visit[r][c]=true;
        check(board,word,visit,n,m,r-1,c,i+1,found);
        check(board,word,visit,n,m,r+1,c,i+1,found);
        check(board,word,visit,n,m,r,c+1,i+1,found);
        check(board,word,visit,n,m,r,c-1,i+1,found);
        //check(board,word,visit,n,m,r-1,c,i+1;found);
        visit[r][c]=false;
    }
}