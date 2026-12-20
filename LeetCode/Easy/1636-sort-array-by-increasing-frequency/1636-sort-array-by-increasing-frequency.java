class Solution {
    public int[] frequencySort(int[] nums) {
        
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        ArrayList<Map.Entry<Integer,Integer>> li = new ArrayList<>(map.entrySet());
        li.sort((a,b)->{
            if(a.getValue()!=b.getValue()){
                return a.getValue()-b.getValue();
            }
            return b.getKey()-a.getKey();
            
        });
        int[] arr = new int[nums.length];
        int i=0;
        for(Map.Entry<Integer,Integer> m:li ){
            while(m.getValue()>0){
                arr[i++]=m.getKey();
                map.put(m.getKey(),m.getValue()-1);
            }
        }
        return arr;
    }
}