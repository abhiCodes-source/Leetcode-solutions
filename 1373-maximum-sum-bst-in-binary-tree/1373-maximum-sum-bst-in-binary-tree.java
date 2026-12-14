class Solution {
    int m = Integer.MIN_VALUE;
    int n = Integer.MAX_VALUE;
    int maxSum = Integer.MIN_VALUE;
    public int[] dfs(int[] arr, TreeNode root) {
        if (root == null) return new int[]{0, n, m};
        if (root.left == null && root.right == null) {
            maxSum = Math.max(maxSum, root.val);
            return new int[]{root.val, root.val, root.val};
        }
        int[] leftans = dfs(arr, root.left);
        int[] rightans = dfs(arr, root.right);
        if (root.val > leftans[2] && root.val < rightans[1]) {
            int sum = root.val + leftans[0] + rightans[0];
            maxSum = Math.max(maxSum, sum);
            int min = Math.min(root.val, leftans[1]);
            int max = Math.max(root.val, rightans[2]);
            return new int[]{sum, min, max};
        }
        else {
            return new int[]{0, Integer.MIN_VALUE, Integer.MAX_VALUE};
        }
    }
    public int maxSumBST(TreeNode root) {
        dfs(new int[3], root);
        return Math.max(0, maxSum);
    }
}
