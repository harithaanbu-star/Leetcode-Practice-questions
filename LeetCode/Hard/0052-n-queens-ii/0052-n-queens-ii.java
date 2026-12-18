class Solution {
    public int totalNQueens(int n) {
        boolean [] col = new boolean[n];
        boolean[] dig1=new boolean[2*n-1];
        boolean[] dig2 = new boolean[2*n-1];
        
        return  solve(0,col,dig1,dig2,n);
    }
    public int solve(int i,boolean[] col,boolean[] dig1,boolean[] dig2,int n){
        if(i==n){
            return 1;
        }
        int cnt=0;
        for(int j=0;j<n;j++){
            
        int x =i-j+n-1;
        int y=i+j;
        //cnt+=1;
        if(col[j]||dig1[x]||dig2[y]){
            continue;
        }
        col[j]=true;dig1[x]=true;dig2[y]=true;
        cnt+=solve(i+1,col,dig1,dig2,n);
        col[j]=false; dig1[x]=false; dig2[y]=false;
       // cnt-=1;
        }
        return cnt;
    }
}