class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int st =0;
        int en=0;
        int n=nums.length;
        int cnt=0;
        int odd=0;
        int even =0;
        while(en<n){
            if(nums[en]%2 !=0){
                odd++;
               // even=0;
            }
            // if(odd==k){
            //     cnt++;
            // }
            while(odd>k){
                if(nums[st]%2 !=0){
                    odd--;
                    even=0;
                }
                st++;

            }
            if(odd==k){
                int temp=st;
                even =0;
                while(temp<en && nums[temp]%2 ==0){
                    even++;
                    temp++;
                }
                cnt+=even+1;
            }
            // cnt+=en-st+1;
            en++;
        }
        
        return cnt;
    }
}