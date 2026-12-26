class Solution {
    public boolean wordPattern(String p, String s) {
        String [] words= s.split(" ");
        if(p.length() != words.length) return false;
        HashMap<Character, String> map = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();
        for(int i =0; i<p.length(); i++){
            char ele = p.charAt(i);
            String ch = words[i];
            if(map.containsKey(ele)){
                if(!map.get(ele).equals(ch)){
                    return false;
                }
            }
            else{
                if(map2.containsKey(ch)){
            
                    return false;
                }
            }
            
            map.put(ele, ch);
            map2.put(ch, ele);
        }
        return true;
    }
}