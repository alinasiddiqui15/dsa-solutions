class Solution {
    List<Integer> li = new ArrayList<>();
    public List<Integer> inOrder(TreeNode root) {
        if(root != null) {
            inOrder(root.left);
            li.add(root.val);
            inOrder(root.right);
        }
        return li;
    }
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        inOrder(root1);
        inOrder(root2); 
        Collections.sort(li);
        return li;       
    }
}