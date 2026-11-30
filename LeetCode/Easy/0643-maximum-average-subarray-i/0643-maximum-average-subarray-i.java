class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        double maxavg =Integer.MIN_VALUE;
        int st =0;
        int en=k;
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        maxavg = Math.max(maxavg , (double) sum/k);
        while(en<nums.length){
            sum-=nums[st];
            sum+=nums[en];
            maxavg=Math.max(maxavg ,(double) sum/k);
            st++;
            en++;
        }
        return maxavg;
    }
}