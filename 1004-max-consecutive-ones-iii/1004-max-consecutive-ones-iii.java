class Solution {
    public int longestOnes(int[] nums, int k) {
        int countZero = 0;
        int i = 0;
        int j = 0;
        int maxSize = Integer.MIN_VALUE;
        while(j<nums.length && i <nums.length){
            if(nums[j]==1){
                j++;
            }
            else if(nums[j]==0){
                if(countZero < k){
                    countZero++;
                }
                else if(countZero==k){
                    maxSize = Math.max(maxSize , (j-i)+1);
                    while(nums[i]!=0){
                        i++;
                    }
                    i++;
                }
                j++;
            }

        }
        maxSize = Math.max(maxSize , (j-i)+1);
        return maxSize-1;
    }
}