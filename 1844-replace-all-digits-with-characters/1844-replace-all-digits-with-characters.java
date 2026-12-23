class Solution {
    public String replaceDigits(String s) {
        
        StringBuilder sb = new StringBuilder();
        
        char ch = s.charAt(0);
        for(int i = 0 ; i<s.length() ; i++)
        {
            
            if(s.charAt(i)>= 'a' && s.charAt(i)<= 'z')
            {
                sb.append(s.charAt(i));
                ch = s.charAt(i);
            }
            else sb.append((char)(ch+(s.charAt(i) - '0')));
                        
        }
        return sb.toString();
    }
}