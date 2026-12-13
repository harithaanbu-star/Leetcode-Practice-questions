class Solution {
    public int findPeakElement(int[] nums) {
        int max1=nums[0];
        int max2=nums[nums.length-1];
        for(int i=1;i<nums.length-1;i++){
            if(nums[i]>nums[i-1] && nums[i+1]<nums[i]){
                return i;
            }
        }
        if(max1>max2) return 0;
        return nums.length-1;
    }
}