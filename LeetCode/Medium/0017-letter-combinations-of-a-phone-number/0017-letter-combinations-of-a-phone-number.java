class Solution {
    public List<String> letterCombinations(String digits) {
        List<String>  li = new ArrayList<>();
        String[] arr = new String [] {"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};

        letter(arr,li,digits,0,new StringBuilder());
        return li;
    }
    public void letter(String[] arr, List<String> li, String digit,int ind,StringBuilder ans){
        if(ind==digit.length()){
            li.add(String.valueOf(ans));
            return ;
        }

        
            // char d=digit.charAt(i);
            int l=digit.charAt(ind)-'0';
            for(int j=0;j<arr[l-2].length();j++){
                ans.append(arr[l-2].charAt(j));
                letter(arr,li,digit,ind+1,ans);
                ans.deleteCharAt(ans.length()-1);
            
        }
    }
}