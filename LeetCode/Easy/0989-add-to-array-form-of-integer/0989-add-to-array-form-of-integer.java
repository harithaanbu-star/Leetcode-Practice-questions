class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        List<Integer> li = new ArrayList<>();
        int i=num.length-1;
        int carry=0;
        while(i>=0 && k>0){
            int x=num[i--]+k%10+carry;
            k/=10;
            carry=x/10;
            li.add(x%10);
        }while(i>=0){
            int sum=carry+num[i--]%10;
            carry=sum/10;
            li.add(sum%10);
        }while(k>0){
            int cur =carry+k%10;
            k/=10;
            li.add(cur%10);
            carry=cur/10;
        }
        if(carry!=0){
            li.add(carry);
        }
        Collections.reverse(li);
        return li;
    }
}