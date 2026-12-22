class Solution {
    public String removeDuplicateLetters(String s) {
        int [] freq = new int[26];
        boolean [] visited = new boolean[26];
        StringBuilder sb = new StringBuilder();
        for(char c:s.toCharArray()){
            freq[c-'a']++;
        }
        
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            freq[ch-'a']--;
            if(visited[ch-'a']) continue;
            while(sb.length()>0 && sb.charAt(sb.length()-1)>ch && freq[sb.charAt(sb.length()-1)-'a']>0){
                visited[sb.charAt(sb.length()-1)-'a']=false;
                sb.deleteCharAt(sb.length()-1);
                
            }

            sb.append(ch);
            visited[ch-'a']=true;
        }
        return sb.toString();
    }
}