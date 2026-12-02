class Solution {
    public boolean validateBST(TreeNode root, long minVal, long maxVal) {
        if(root == null) return true;
        if(root.val < minVal || root.val > maxVal) return false;
        boolean left = validateBST(root.left, minVal, (long)root.val - 1);
        boolean right = validateBST(root.right, (long)root.val + 1, maxVal);
        return left && right;
    }
    public boolean isValidBST(TreeNode root) {
        return validateBST(root, Integer.MIN_VALUE, Integer.MAX_VALUE);        
    }
}