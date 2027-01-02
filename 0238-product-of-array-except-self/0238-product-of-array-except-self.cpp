class Solution {
public:
    vector<int> productExceptSelf(vector<int>& nums) {
        vector<int>left(nums.size(),1);
        vector<int>right(nums.size(),1);

        for(int i=0;i<nums.size()-1;i++){

                left[i+1]=nums[i]*left[i];

        }
        for(int i=nums.size()-1;i>0;i--){

                right[i-1]=nums[i]*right[i];

        }
        vector<int>ans;
        for(int i=0;i<nums.size();i++){

                
                int temp = left[i]*right[i];
                ans.push_back(temp);
                
        }
        return ans;
        
        

    }
};