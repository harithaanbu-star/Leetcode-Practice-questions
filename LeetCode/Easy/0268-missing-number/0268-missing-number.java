class Solution {
    public int missingNumber(int[] nums) {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        Set<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
            min=Math.min(min,nums[i]);
            set.add(nums[i]);
           // System.out.println(max+" "+min);
        }
       // System.out.println(min!=0);
        if(min!=0) return 0;
        for(int i=min;i<max;i++){
            if(!set.contains(i)){
                return i;
            }
        }
        return max+1;
    }
}