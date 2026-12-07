package Java.LeetCodeInJava.Easy;

import java.util.ArrayDeque;
import java.util.Queue;

import Java.utils.TreeNode;

public class LeetCode_104 {
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);
        return Math.max(leftDepth, rightDepth) + 1;
    }

}
