class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>  list = new ArrayList<>();
        canditar(candidates, new ArrayList<>(), list,0,target);
        return list;
    }

    public void canditar(int[] can , ArrayList<Integer>li, List<List<Integer>> list , int ind ,int target ){
        if(target==0){
            list.add(new ArrayList<>(li));
            return ;
        }
        if(target<0){
            return ; 
        }
        for(int i=ind ;i<can.length;i++){
            target-=can[i];
            li.add(can[i]);
            canditar(can,li,list,i,target);
            target+=li.get(li.size()-1);
            li.remove(li.size()-1);

        }
    }
}