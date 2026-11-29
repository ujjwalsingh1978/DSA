class Solution {
    public boolean detectCapitalUse(String word) {
        int i =0;
        int n = word.length();
        while(i<n){
            char ch = word.charAt(i);
            if(Character.isUpperCase(ch)){
                i++;
            }
            else{
                break;
            }
        }
        if(i==n) return true;
        
        i=0;
        while(i<n){
            char ch = word.charAt(i);
            if(Character.isLowerCase(ch)){
                i++;
            }
            else{
                break;
            }
        }
        if(i==n) return true;

        i=0;

        if(Character.isUpperCase(word.charAt(0))){
            i=1;
            while(i<n){
                if(Character.isLowerCase(word.charAt(i))){
                    i++;
                }
                else{
                    break;
                }
            }
            if(i==n) return true;
        }
        return false;
    
    }
}