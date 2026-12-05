class Solution {
    int count = 0;
    public void helper(TreeNode root, int currMax) {
        if(root == null) return;
        if(root.val >= currMax) {
            count++;
            currMax = root.val;
        }
        helper(root.left, currMax);
        helper(root.right, currMax);
    }
    public int goodNodes(TreeNode root) {
       helper(root, root.val);
       return count;
    }
}