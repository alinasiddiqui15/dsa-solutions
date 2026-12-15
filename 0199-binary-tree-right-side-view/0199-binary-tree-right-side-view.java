class Solution { 
    public void rightView(TreeNode root, List<Integer> ans, int currDepth) {
        if(root == null) return;

        if(currDepth == ans.size()) {
            ans.add(root.val);
        }
        rightView(root.right, ans, currDepth + 1);
        rightView(root.left, ans, currDepth + 1);
    }   
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> li = new ArrayList<>();
        rightView(root, li, 0);return li;       
    }
}