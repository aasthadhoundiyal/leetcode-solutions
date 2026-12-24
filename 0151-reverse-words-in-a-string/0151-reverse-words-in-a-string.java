
class Solution {
    public String reverseWords(String s) {
        int mark = s.length()  ;
        String str = "";
        for (int i=s.length()-1 ; i>=0 ; i--){
            if(s.charAt(i) == ' '){
                if (i+1 < mark){
                    str+= s.substring(i+1,mark);
                    str+= " ";
            
                     

                }
                mark=i;
                
                
            }
        }
        str+= s.substring(0,mark);
        return str.trim();
        
    }
}