class Solution {
    List<Integer>li= new ArrayList<>();
    List<List<Integer>> ans = new ArrayList<>();
    public void Solve(int n , int k , int i){
        if(li.size()==k){
            ans.add(new ArrayList(li));
            return;
        }
        if(i>n) return ;

        li.add(i);
        Solve(n , k , i+1);
        //Backtrack
        li.remove(li.size()-1);
        Solve(n , k , i+1);

        return;
    }
    public List<List<Integer>> combine(int n, int k) {
        Solve( n , k , 1);
        return ans;


    }
}