
class Solution {
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> fl = new ArrayList<>();
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()) {
            int size = q.size();
            double sum = 0;

            int count = size;

            while(size > 0) {
                TreeNode front = q.poll();
                sum += front.val;

                if(front.left != null) q.offer(front.left);
                if(front.right != null) q.offer(front.right);
                size--;
            }
            fl.add(sum / count);
        }
        return fl;
    }
}
