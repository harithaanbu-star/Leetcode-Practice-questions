class Solution {
    public int numSubseq(int[] nums, int target) {
        int mod =(int) Math.pow(10,9)+7;
        int arr[] = new int[nums.length];
        int i=0;
        Arrays.sort(nums);
        int cnt=0;
        int j=nums.length-1;
        arr[0]=1;
        for(int l=1;l<nums.length;l++){
            arr[l]=(int)(((long)arr[l-1]*2)%mod);
        }
        while(i<=j){
            if((long) nums[i]+nums[j]<=target){
                cnt=(int)((long)cnt + (arr[j-i]))%mod;
                i++;    
            }else{
                j--;
            }
        }
        return cnt%mod;
    }
}