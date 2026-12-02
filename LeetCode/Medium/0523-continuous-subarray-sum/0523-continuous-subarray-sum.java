class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int tot=0;
        for(int i=0;i<nums.length;i++){
            tot+=nums[i];
            int re=tot%k;
            if(map.containsKey(re)){
                int pre=map.get(re);
                if(i-pre>=2){
                    return true;
                }
            }else
            map.put(re,i);
        }
        return false;
    }
}