class Solution {
    public int Solve(int n) {

        if (n == 0 || n == 1) return 1;

        int ans = 0;

        for (int i = 1; i <= n; i++) {

            int left = Solve(i - 1);
            int right = Solve(n - i);

            ans += left * right;
        }

        return ans;
    }

    public int numTrees(int n) {
        return Solve(n);
    }
}