class Solution {
public:
    int largestInteger(int n, int sum) {
         
        int x = 9;
        int ans = 0;
        while(n>0){
            if(sum < x) x = sum;
            ans = (ans*10)+x;
            sum -= x;
            n--;
        }
        if(sum!=0) return -1;
        return ans;
    }
};