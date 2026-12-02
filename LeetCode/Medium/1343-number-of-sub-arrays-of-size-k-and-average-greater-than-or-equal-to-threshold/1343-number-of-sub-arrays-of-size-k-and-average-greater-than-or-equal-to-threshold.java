class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n= arr.length;
        int st =0;
        int en =k;
        int tot=0;
        int cnt=0;
        for(int i=0;i<k;i++){
            tot+=arr[i];
        }
        if(tot/k >=threshold){
            cnt++;
        }while(en<n){
            tot-=arr[st++];
            tot+=arr[en];
            en++;
            if(tot/k >=threshold) cnt++;
        }
        return cnt;
    }
}