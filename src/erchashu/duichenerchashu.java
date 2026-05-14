package erchashu;

public class duichenerchashu {

    public static void main(String[] args) {
        System.out.println(11);
    }


    public class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }



    /*
    * 注意递归是怎么实现的，递归比较的应该是左右子树，而不是左右的节点
    * */
    public boolean isSymmetric(TreeNode root) {
        if (root == null) {
            return true;
        }
        return isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode left, TreeNode right) {
        // 两个节点都为空，对称
        if (left == null && right == null) {
            return true;
        }
        // 一个为空一个不为空，不对称
        if (left == null || right == null) {
            return false;
        }
        // 两个节点值不相等，不对称
        if (left.val != right.val) {
            return false;
        }
        // 递归比较：左节点的左子树与右节点的右子树，左节点的右子树与右节点的左子树
        return isMirror(left.left, right.right) && isMirror(left.right, right.left);
    }


}
