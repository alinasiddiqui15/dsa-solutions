
import java.util.*;

class Solution {

    public void helper(List<List<Integer>> fl, List<Integer> cl, boolean[] check, int[] nums) {
        // Base case
        if (cl.size() == nums.length) {
            fl.add(new ArrayList<>(cl));
            return;
        }
        // Try every element
        for (int i = 0; i < nums.length; i++) {
            if (check[i] == false) {

                // Choose
                cl.add(nums[i]);
                check[i] = true;

                // Recursive call
                helper(fl, cl, check, nums);

                // Backtracking
                cl.remove(cl.size() - 1);
                check[i] = false;
            }
        }
    }
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> fl = new ArrayList<>();
        List<Integer> cl = new ArrayList<>();
        boolean[] check = new boolean[nums.length];
        helper(fl, cl, check, nums);
        return fl;
    }
}
