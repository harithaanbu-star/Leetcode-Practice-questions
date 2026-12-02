class Solution {
    public int splitArray(int[] nums, int k) {
        int low=0;
        int high=0;
        for(int i=0;i<nums.length;i++){
            low=Math.max(nums[i],low);
            high+=nums[i];
        }
        
        int ans=high;
        while(low<=high){
            int cnt=1;
            int mid =low+(high-low)/2;
            int sum=0;
            for(int i=0;i<nums.length;i++){
                if(sum+nums[i]>mid){
                    sum=nums[i];
                    cnt++;
                }else{
                    sum+=nums[i];
                    
                }
            }
            if(cnt<=k){
                high=mid-1;
                ans=mid;
            }else{
                low=mid+1;
            }
        }
        return ans;
    }
}