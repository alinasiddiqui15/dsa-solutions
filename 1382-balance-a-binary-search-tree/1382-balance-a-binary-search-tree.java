class Solution {
    public void inorder(TreeNode node, List<Integer> li) {
        if (node == null) return;
        inorder(node.left, li);
        li.add(node.val);
        inorder(node.right, li);
    }
    public TreeNode build(List<Integer> li, int l, int h) {
        if (l > h) return null;
        int mid = l + (h - l) / 2;
        TreeNode node = new TreeNode(li.get(mid));
        node.left  = build(li, l, mid - 1);
        node.right = build(li, mid + 1, h);
        return node;
    }
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> li = new ArrayList<>();
        inorder(root, li);
        return build(li, 0, li.size() - 1);
    }
}