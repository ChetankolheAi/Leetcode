class Solution {
    List<String> ans = new ArrayList<>();
    public void Solve(String s , StringBuilder sb , int i){

        if(i >=  s.length()){
            ans.add(sb.toString());
            return ;
        }
        char ch = s.charAt(i);
        if (Character.isDigit(ch)) {
            sb.append(ch);
            Solve(s , sb , i+1);
            sb.deleteCharAt(sb.length() - 1);
            return;
        }
        sb.append(Character.toUpperCase(ch));
        Solve(s , sb , i+1);
        sb.deleteCharAt(sb.length() - 1);
        sb.append(Character.toLowerCase(ch) );
        Solve(s , sb , i+1);
        sb.deleteCharAt(sb.length() - 1);
        return ;
    }
    public List<String> letterCasePermutation(String s) {
        Solve(s , new StringBuilder() , 0);
        return ans;
    }
}