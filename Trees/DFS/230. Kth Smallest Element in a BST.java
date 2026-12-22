// Recovered from your Java code shared in our practice chat. Formatting normalized; algorithm unchanged.
import java.util.ArrayList;

// TreeNode is supplied by LeetCode.
class Solution {
    public int kthSmallest(TreeNode root, int k) {
        ArrayList<Integer> list = new ArrayList<>();
        inorder(root, list);
        return list.get(k - 1);
    }
    private void inorder(TreeNode root, ArrayList<Integer> list) {
        if (root == null) return;
        inorder(root.left, list);
        list.add(root.val);
        inorder(root.right, list);
    }
}
