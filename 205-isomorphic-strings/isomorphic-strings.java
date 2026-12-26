class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character, Character> map = new HashMap<>();
        HashMap<Character, Character> map2 = new HashMap<>();
        for(int i =0; i<s.length(); i++){
            char ele = s.charAt(i);
            char ch = t.charAt(i);
            if(map.containsKey(ele)){
                if(map.get(ele) != ch ){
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