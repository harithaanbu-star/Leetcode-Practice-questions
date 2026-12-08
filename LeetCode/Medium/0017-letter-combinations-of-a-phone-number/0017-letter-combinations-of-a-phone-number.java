class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> li = new ArrayList<>();
        HashMap<Integer,List<Character>> map = new HashMap<>();
        map.put(2,new ArrayList(Arrays.asList('a','b','c')));
        map.put(3,new ArrayList(Arrays.asList('d','e','f')));
        map.put(4,new ArrayList(Arrays.asList('h','g','i')));
        map.put(5,new ArrayList(Arrays.asList('j','k','l')));
        map.put(6,new ArrayList(Arrays.asList('n','m','o')));
        map.put(7,new ArrayList(Arrays.asList('p','q','r','s')));
        map.put(8,new ArrayList(Arrays.asList('v','t','u')));
        map.put(9,new ArrayList(Arrays.asList('x','y','z','w')));

        
        backtrack(digits,map,0,new StringBuilder(), li);
        return li;
    }

    public void  backtrack(String digits, HashMap<Integer,List<Character>> map , int ind , StringBuilder sb, List<String> li){

        if(ind==digits.length()){
            li.add(sb.toString());
            return;
        }
        int d = digits.charAt(ind)-'0';
        List<Character> chars= map.get(d);
        for(int i=0;i<chars.size();i++){
            sb.append(chars.get(i));
            backtrack(digits,map, ind+1,sb, li);
            sb.deleteCharAt(sb.length()-1);
        }

        
    }
}