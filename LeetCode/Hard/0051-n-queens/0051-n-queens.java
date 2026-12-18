class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> list = new ArrayList<>();
        boolean[] col = new boolean[n];
        //boolean[] row = new boolean[n];
        boolean [] dig1 = new boolean[2*n-1];
        boolean[] dig2 = new boolean[2*n-1];
        //for(int i=0;i<n;i++){
            solve(n,col,dig1,dig2,0,list,new ArrayList());
        //}
        return list;
    }
    public void solve(int n , boolean[] col,boolean[] dig1,boolean[] dig2,int i,List<List<String>>list,List<String>li){
        if(i==n){
            list.add(new ArrayList<>(li));
            return ;
        }

        for(int j=0;j<n;j++){
            int x = i-j+n-1;
            int y =i+j;
            if(col[j]||dig1[x]||dig2[y]){
                continue;
            }
            char [] arr =new char[n];
            Arrays.fill(arr,'.');
            arr[j]='Q';
            col[j]=true;
            li.add(String.valueOf(arr));
           // row[j]=true;
            dig1[x]=true;
            dig2[y]=true;
            solve(n,col,dig1,dig2,i+1,list,li);
            li.remove(li.size()-1);
            col[j]=false;
          //  row[j]=false;
            dig1[x]=false;
            dig2[y]=false;
        }
    }
}