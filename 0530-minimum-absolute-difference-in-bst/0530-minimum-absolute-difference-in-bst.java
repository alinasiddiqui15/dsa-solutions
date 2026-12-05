class Solution {
    List<Integer> li = new ArrayList<>();
    public void inOrder(TreeNode root) {
        if(root != null) {
            inOrder(root.left);
            li.add(root.val);
            inOrder(root.right);
        }        
    }
    public int getMinimumDifference(TreeNode root) {
       inOrder(root); 

       int min = Integer.MAX_VALUE;   
       for(int i=1; i<li.size(); i++) {
        int diff = li.get(i) - li.get(i-1);

        if(diff < min) {
            min = diff;
        }
       } 
       return min;          
    }
}