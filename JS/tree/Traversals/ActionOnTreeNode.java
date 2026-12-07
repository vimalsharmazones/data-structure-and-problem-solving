package JS.tree.Traversals;

import Java.utils.TreeNode;

@FunctionalInterface
public interface ActionOnTreeNode {
    public void action(TreeNode node);
}