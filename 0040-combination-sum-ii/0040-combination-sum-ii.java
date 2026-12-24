class Solution {
    List<Integer>li  = new ArrayList<>();
    List<List<Integer>> ans = new ArrayList<>();
    // Set<String>s = new HashSet<>();
    int sum = 0;
    public void Solve(int[] can ,int i, int target)
    {   

        
    
        if(sum == target){
            // String csv = String.join("", li.stream().map(String::valueOf).toList());
            // if(!s.contains(csv)){
            //     s.add(csv);
            // }
            ans.add(new ArrayList<>(li));
            return;
        }
        if(i >= can.length || sum > target) return;
        
        
        //take
        sum += can[i];
        li.add(can[i]);
        Solve(can ,i+1, target);

        //Not take
        sum -= can[i];
        li.remove(li.size()-1);
        
        while (i + 1 < can.length && can[i] == can[i + 1]) {
            i++;
        }
        Solve(can ,i+1, target);
           
        
        return;
    }
    public List<List<Integer>> combinationSum2(int[] can, int target) {
        Arrays.sort(can);
        Solve(can , 0 , target);   
        return ans;
    }
}