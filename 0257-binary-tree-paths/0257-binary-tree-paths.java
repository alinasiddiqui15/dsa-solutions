class Solution {
    public void dfs(TreeNode root, List<String> ans, String curr) {
        if(root == null) return;

        if(root.left == null && root.right == null) {
            curr = curr + root.val;
            ans.add(curr);
            return;
        } 
        dfs(root.left, ans, curr + root.val + "->");
        dfs(root.right, ans, curr + root.val + "->");
    }
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> li = new ArrayList<>();
        dfs(root, li, "");
        return li;       
    }
}