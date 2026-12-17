class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        HashSet<List<Integer>> set = new HashSet<>();
        Arrays.sort(nums);       //subset(nums,0,)
        List<List<Integer>> list = new ArrayList<>();
        subset(nums,set,new ArrayList<>(),0);
        for(List<Integer> s:set){
            list.add(s);
        }
        
        return list;
    }
    public void subset(int[] nums,HashSet<List<Integer>> set ,ArrayList<Integer> li ,int ind){
        set.add(new ArrayList<>(li));
        //System.out.println(set);
        for(int i=ind;i<nums.length;i++){
            li.add(nums[i]);
            subset(nums,set,li,i+1);
            li.remove(li.size()-1);
        }
    }
}