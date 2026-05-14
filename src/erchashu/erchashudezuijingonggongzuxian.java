package erchashu;

import com.sun.source.tree.Tree;

public class erchashudezuijingonggongzuxian {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        TreeNode p = new TreeNode(5);
        TreeNode q = new TreeNode(1);

        root.left = p;
        root.right = q;
        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);
        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);
        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);
        TreeNode node1 = root.left.left;
        TreeNode node2 = root.left.right.right;

        TreeNode result = lowestCommonAncestor(root, node1, node2);
        System.out.println(result.val);
    }



    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int x) { val = x; }
    }




    /*
    * 不好理解就背下来吧，实现方法好理解(维护当前节点，在左右两边寻找，两边都找到就返回当前节点，左边找到就返回左边，右边找到就返回右边，更新当前节点为找到的那一侧)
    * 就是代码不好理解
    * */
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        // 基础情况：节点为空或找到目标节点
        if (root == null || root == p || root == q) {
            return root;
        }

        // 在左右子树中递归搜索
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);

        // 根据搜索结果判断最近公共祖先
        if (left != null && right != null) {
            return root; // p和q分别在左右子树
        }

        return left != null ? left : right; // 返回非空的结果
    }


}
