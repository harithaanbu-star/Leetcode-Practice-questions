class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        HashSet<List<Integer>>  set = new HashSet<>();
        List<List<Integer>> list = new ArrayList<>();
        cantar(candidates,0,set,new ArrayList<>(),target);
        for(List<Integer> s: set){
            list.add(s);
        }
        return list;
    }

    public void cantar(int[]nums, int ind, HashSet<List<Integer>>  set,List<Integer> li,int tar){
        
        if(tar==0){
            set.add(new ArrayList<>(li));
            return;
        }
        if(tar<0){
            return;
        }
        for(int i=ind;i<nums.length;i++){
            if(i>ind && nums[i]==nums[i-1]){
                continue;
            }
            if(nums[i]>tar) break;
            tar-=nums[i];
            li.add(nums[i]);
            cantar(nums,i+1,set,li,tar);
            tar+=li.get(li.size()-1);
            li.remove(li.size()-1);
        }

    }
}