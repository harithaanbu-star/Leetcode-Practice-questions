class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        int s=0;
        int p=0;
        for(int i=0;i<nums.length;i++){
            s+=nums[i];
            s=s%k;
            if(set.contains(s)){
                return true;
            }else{
                
                set.add(p);
                p=s;
            }
        }
        return false;
    }
}