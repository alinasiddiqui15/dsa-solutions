class Solution {
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        if(root == null) return ans;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()) {
            int max = Integer.MIN_VALUE;
            int size = q.size();

            for(int i=0; i<size; i++) {
                TreeNode front = q.poll();
                max = Math.max(max, front.val);
                if(front.left != null) q.offer(front.left);
                if(front.right != null) q.offer(front.right);
            }
            ans.add(max);
        }
        return ans;
    }
}