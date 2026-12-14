class Solution {
    int maxSum = 0;
    public int[] dfs(TreeNode root) {
        if (root == null) {
            return new int[]{0, Integer.MAX_VALUE, Integer.MIN_VALUE};
        }
        int[] leftans = dfs(root.left);
        int[] rightans = dfs(root.right);
        if (root.val > leftans[2] && root.val < rightans[1]) {
            int sum = root.val + leftans[0] + rightans[0];
            maxSum = Math.max(maxSum, sum);
            int min = Math.min(root.val, leftans[1]);
            int max = Math.max(root.val, rightans[2]);
            return new int[]{sum, min, max};
        }
        return new int[]{0, Integer.MIN_VALUE, Integer.MAX_VALUE};
    }
    public int maxSumBST(TreeNode root) {
        dfs(root);
        return maxSum;
    }
}