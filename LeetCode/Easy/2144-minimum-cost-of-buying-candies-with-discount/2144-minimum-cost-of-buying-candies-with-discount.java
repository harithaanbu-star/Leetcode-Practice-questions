class Solution {
    public int minimumCost(int[] nums) {
        int n=nums.length;
        if(n<=1){
            return nums[0];
        }
        if(n==2){
            return nums[0]+nums[1];
        }
        Arrays.sort(nums);
        int cost=0;
        for(int i=n-1;i>=0;i--){
            cost+=nums[i--];
            if(i>=0){
                cost+=nums[i--];
            }
        }
        return cost;
    }
}