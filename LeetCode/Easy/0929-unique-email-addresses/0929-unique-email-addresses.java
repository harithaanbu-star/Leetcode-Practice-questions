class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> li = new HashSet<>();
        for(int i=0;i<emails.length;i++){
            StringBuilder sb = new StringBuilder(emails[i]);
            int at = sb.indexOf("@");
            String first =sb.substring(0,at);
            String second =sb.substring(at+1,sb.length());
            if(sb.substring(0,at).contains("+")){
                first=sb.substring(0,sb.indexOf("+"));
            }
            while(first.contains(".")){
                int x =first.indexOf(".");
                first=first.substring(0,x)+first.substring(x+1,first.length());
            }
            //if(second.contains())

        String ss = first+sb.substring(at)+second;
        li.add(ss);
        }
        System.out.println(li);
        return li.size();
    }
}