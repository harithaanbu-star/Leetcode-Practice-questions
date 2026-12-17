class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        sub(list , new ArrayList(),nums,nums.length,0);
        return list;
    }
    public void sub(List<List<Integer>> list,List<Integer> li , int[] nums,int n,int ind){
        list.add(new ArrayList<>(li));
        for(int i=ind;i<n;i++){
            li.add(nums[i]);
            
            sub(list,li,nums,n,i+1);
            //list.add(new ArrayList<>(li));
            li.remove(li.size()-1);
        }
    }
}