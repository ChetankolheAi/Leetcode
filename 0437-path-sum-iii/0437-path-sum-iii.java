/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    Map<Long, Integer> map = new HashMap<>();    
    int count = 0;
     public void Solve(TreeNode root, int targetSum, long rSum) {

        if (root == null) return;

        rSum += root.val;

        // Count valid paths
        count += map.getOrDefault(rSum - targetSum, 0);

        // Store current prefix sum
        map.put(rSum, map.getOrDefault(rSum, 0) + 1);

        Solve(root.left, targetSum, rSum);
        Solve(root.right, targetSum, rSum);

        // Backtracking
        map.put(rSum, map.get(rSum) - 1);
    }
    public int pathSum(TreeNode root, int targetSum) {
        map.put(0L, 1);
        Solve(root , targetSum , 0);
        return count;
    }
}