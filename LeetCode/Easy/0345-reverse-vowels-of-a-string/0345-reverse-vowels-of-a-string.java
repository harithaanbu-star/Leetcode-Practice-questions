class Solution {
    public String reverseVowels(String s) {
        int i=0;
        int j=s.length()-1;
        List<Character> vow = new ArrayList<>(Arrays.asList('a','e','i','o','u','A','E','I','O','U'));
        char [] arr = s.toCharArray();
        while(i<j){
            
            if(!vow.contains(arr[i]) && !vow.contains(arr[j]) ){
                i++;
                j--;
            }else if(vow.contains(arr[i]) && !vow.contains(arr[j])){
                j--;
            }else if (!vow.contains(arr[i]) && vow.contains(arr[j]) ){
                i++;
            }else{
                char temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
                j--;
            }
        
        }
        return String.valueOf(arr);
    }
}