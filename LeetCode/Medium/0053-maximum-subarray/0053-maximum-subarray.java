class Solution {
    public int maxSubArray(int[] nums) {
        int st =0;
        int en=0;
        int tem=0;
        int sum=0;
        int maxs=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum>maxs){
                st=tem;
                en=i;
                maxs=sum;
            }
            if(sum<0){
                sum=0;
                tem=i+1;
            }
        }
        return maxs;
    }
}