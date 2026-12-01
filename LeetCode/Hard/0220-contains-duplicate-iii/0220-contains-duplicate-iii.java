class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> set = new TreeSet<>();
        for(int i=0;i<nums.length;i++){
            long num = nums[i];
            Long dif = set.floor(num+valueDiff);
            if(dif!=null && dif>=num-valueDiff){
                return true;
            }
            set.add(num);
            if(set.size()>indexDiff){
                set.remove((long)nums[i-indexDiff]);
            }

        }
        return false;
    }
}