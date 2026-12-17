class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return targetsum(nums,target,0,0);
    }
    public int targetsum(int[] nums,int st ,int ind,int tar){
        if(ind==nums.length){
            if(st==tar){
                return 1;
            }else{
                return 0;
            }
        }
        for(int i=ind;i<nums.length;i++){
            int plus=targetsum(nums, st+nums[i],i+1,tar);
            int min =targetsum(nums, st-nums[i], i+1,tar);
            return plus+min;
        }
        return 0;
    }
}