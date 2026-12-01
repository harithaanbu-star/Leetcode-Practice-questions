class Solution {
    public int findLHS(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum=0;
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);

        }

        for(int k : map.keySet()){
            if(map.containsKey(k+1))
            sum=Math.max(sum , map.get(k)+map.get(k+1));
        }
        return sum;
    }
}