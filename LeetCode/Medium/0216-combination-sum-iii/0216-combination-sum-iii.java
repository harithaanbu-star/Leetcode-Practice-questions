class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<Integer> arr = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> li = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        combination(arr,k,n,set,new ArrayList(),0);
        for(List<Integer> l:set){
            list.add(l);
        }
        return list;
    }
    public void combination(List<Integer> arr ,int k,int n ,HashSet<List<Integer>> set, List<Integer> li,int ind){
        if(k==0 && n==0){
            set.add(new ArrayList<>(li));
            return ;
        }
        if(k<0 || n<0){
            return ;
        }
        for(int i=ind;i<arr.size();i++){
            n-=arr.get(i);
            li.add(arr.get(i));
            combination(arr,k-1,n,set,li,i+1);
            
            n+=li.get(li.size()-1);
            li.remove(li.size()-1);
           // k++;
        }
    }
}