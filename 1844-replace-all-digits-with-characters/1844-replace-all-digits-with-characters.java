class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder sb = new StringBuilder();
        
        char ch = s.charAt(0);
        for(int i = 0 ; i<s.length() ; i++){
            
            if(s.charAt(i)>= 'a' && s.charAt(i)<= 'z'){
                sb.append(s.charAt(i));
                ch = s.charAt(i);
            }
            else{
                int toAdd = s.charAt(i) - '0';            
                char newCh = (char)(ch+toAdd);

                sb.append(newCh);
            }
            
        }
        return sb.toString();
    }
}