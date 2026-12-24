
class Solution {
    public String reverseWords(String s) {
        int mark = s.length()  ;
        StringBuilder str = new StringBuilder();
        for (int i=s.length()-1 ; i>=0 ; i--){
            if(s.charAt(i) == ' '){
                if (i+1 < mark){
                    str.append(s.substring(i+1,mark));
                    str.append(" ");
            
                     

                }
                mark=i;
                
                
            }
        }
        if (mark>0){
            str.append(s.substring(0,mark));

        }
        
        return str.toString().trim();
        
    }
}