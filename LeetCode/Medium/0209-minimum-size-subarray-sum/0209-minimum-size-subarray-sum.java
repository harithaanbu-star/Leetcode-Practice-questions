class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int maxle =1000000;
        int st =0;
        int en=0;
        int sum=0;
        while(en<nums.length){
            sum+=nums[en++];
            while(sum>=target){
                    maxle=Math.min(maxle,en-st);
                    sum-=nums[st++];}

            
            //en++;
        }
        return maxle==1000000  ? 0 : maxle;
    }
}