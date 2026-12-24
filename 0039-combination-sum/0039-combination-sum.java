class Solution {
    
    List<Integer>li  = new ArrayList<>();
    List<List<Integer>> ans = new ArrayList<>();
    int sum = 0;
    public void Solve(int[] can ,int j, int target)
    {   

        if(sum > target){
            return ;
        }
        if(sum == target){
            ans.add(new ArrayList<>(li));
            return ;
        }
        for( int i = j ; i < can.length ; i++ )
        {
            sum += can[i];
            li.add(can[i]);
            System.out.println(li.get(0) +","+ sum);
            Solve(can ,i, target);
            sum -= can[i];
            li.remove(li.size()-1);
           
        }
        return;
    }
    public List<List<Integer>> combinationSum(int[] can, int target) {
        Solve(can ,0,target);
        return ans;

    }
}