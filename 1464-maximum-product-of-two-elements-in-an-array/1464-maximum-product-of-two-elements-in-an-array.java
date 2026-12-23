class Solution {
    public int maxProduct(int[] nums) {
        int Maxi = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            Maxi = Math.max(Maxi , nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i] == Maxi ){
                nums[i] = -1;
                break;
            }
        }
        int Maxi1 = Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            Maxi1 = Math.max(Maxi1 , nums[i]);
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i] == Maxi1 ){
                nums[i] = -1;
                break;
            }
        }
        return  (Maxi-1)*(Maxi1-1);
    }
}