class Solution {
    public int helper(TreeNode root, int sum) {
        if(root == null) return 0; 
        sum = sum * 10 + root.val;

        if(root.left == null && root.right == null) return sum;
        int ls = helper(root.left, sum);
        int rs = helper(root.right, sum);
        return ls + rs;
    }
    public int sumNumbers(TreeNode root) {
        return helper(root, 0);        
    }
}