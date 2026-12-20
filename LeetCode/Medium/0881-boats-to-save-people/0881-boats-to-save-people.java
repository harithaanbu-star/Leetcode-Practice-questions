class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int max=0;
        List<Integer> li = new ArrayList<>();
        for(int x: people){
            li.add(x);
        }
        Collections.sort(li,(a,b)->Integer.compare(b,a));
        int i=0;
        int j=li.size()-1;
        while(i<=j){
        if(li.get(i)+li.get(j)<=limit){
            i++;
            j--;
            max++;
        }else if(li.get(i)<=limit){
            max++;
            i++;
        } }
        return max;
    }
}