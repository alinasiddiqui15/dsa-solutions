class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> fl = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        if (root == null) {
            return fl;
        }

        while(!q.isEmpty()) {
            int size = q.size();
            List<Integer> cl = new ArrayList<>();
            while(size > 0) {
                TreeNode front = q.poll();
                cl.add(front.val);
                if(front.left != null) q.offer(front.left);
                if(front.right != null) q.offer(front.right);
                size--;
            }
            fl.add(cl);
        }  
        return fl;      
    }
}