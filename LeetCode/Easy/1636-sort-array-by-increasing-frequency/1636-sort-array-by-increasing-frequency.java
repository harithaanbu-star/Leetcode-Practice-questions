class Solution {
    public int[] frequencySort(int[] nums) {
        LinkedHashMap<Integer,Integer> limap = new LinkedHashMap<>();
        for(int i=0;i<nums.length;i++){
            limap.put(nums[i],limap.getOrDefault(nums[i],0)+1);
        }

        int[] ans = new int[nums.length];
        int j=0;
        ArrayList<Map.Entry<Integer,Integer> > list = new ArrayList<>(limap.entrySet());
        Collections.sort(list,(a,b)->{
        if(a.getValue()!=b.getValue()){
            return a.getValue()-b.getValue();}
        return b.getKey()-a.getKey();
        });
        for(Map.Entry<Integer,Integer> m :list){
            for(int i=0;i<m.getValue();i++){
                ans[j]=m.getKey();
                j++;
            }
        }
        return ans;
    }
}