class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>ans = new ArrayList<>();
        ans.add(List.of(1));
        for(int i=0;i<numRows-1;i++){
            List<Integer>temp = new ArrayList<>();
            temp.add(1);
            for(int j=0;j<ans.get(i).size()-1;j++){
                int sum = ans.get(i).get(j)+ans.get(i).get(j+1);
                temp.add(sum);
            }
            temp.add(1);
            ans.add(temp);
        }
        return ans;

    }
}