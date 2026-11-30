class Solution {
    public int findLHS(int[] nums) {
        Arrays.sort(nums);
        int l=0;
        int r=1;
        int res=0;
        while(r<nums.length){
            int dif = nums[r]-nums[l];
            if(dif==1){
                res= Math.max(res, r-l+1);
            }
            if(dif>1){
                l++;
            }else if(dif<=1){
                r++;
            }
        }
        return res;
    }
}