class Solution {
    public void inorder(TreeNode root, List<Integer> li) {
        if(root == null) return;
        inorder(root.left, li);
        li.add(root.val);
        inorder(root.right, li);
    }
    public TreeNode createBST(List<Integer> li, int low, int high) {
        if(low > high) return null;

        int mid = low + (high - low) / 2;
        TreeNode root = new TreeNode(li.get(mid));
        root.left = createBST(li, low, mid-1);
        root.right = createBST(li, mid+1, high);

        return root;
    }
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> li = new ArrayList<>();
        inorder(root, li);  
        return createBST(li, 0, li.size()-1);      
    }
}