class Solution {
    List<List<Integer>> ans = new ArrayList<>();
    List<Integer>a1 = new ArrayList<>();
    public void Solve(int[] nums , int index){
        
        //BaseCase
        if(index == nums.length){
            ans.add(new ArrayList<>(a1));
            return;
        }
        Set<Integer> set = new HashSet<>();
        for(int j = index ; j<nums.length;j++){
            
            //Check Duplicates
            if (set.contains(a1.get(j))) continue;
            set.add(a1.get(j));

            //Swap
            int temp1 = a1.get(index);
            a1.set(index, a1.get(j));
            a1.set(j, temp1);

            Solve(nums , index+1);

            //Backterack
            int temp12 = a1.get(index);
            a1.set(index, a1.get(j));
            a1.set(j, temp12);

        }
        return;
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        for(int i=0;i<nums.length;i++){
            a1.add(nums[i]);
        }
        Solve(nums , 0);
        return ans;
    }
}