class Solution {
    List<Integer> li = new ArrayList<>();
    public int inOrder(TreeNode root) {
        if(root != null) {
            inOrder(root.left);
            li.add(root.val);
            inOrder(root.right);
        }
        return li;
    }
    public int getMinimumDifference(TreeNode root) {
        for(int i=0; i<n; i++) {
            if(li.get() <)
        }        
        return inOrder(root);               
    }
}