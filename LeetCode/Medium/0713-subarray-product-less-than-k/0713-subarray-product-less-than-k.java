class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int st=0;
        int en=0;
        int p=1;
        int cnt=0;
        if(k<=1){
            return 0;
        }
        while(en<nums.length){
            p*=nums[en];
            while(p>=k ){
                //st++;
                p/=nums[st];
                st++;

            }
            
            cnt+=en-st+1;
            en++;
        }
        return cnt;
    }
}