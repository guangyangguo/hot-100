package erchashu;

public class erchashudezhijing {

    private int maxDiameter = 0;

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
    * 二叉树的 直径 是指树中任意两个节点之间最长路径的 长度
    * ！！！这条路径可能经过也可能不经过根节点 root！！！
    * 维护一个全局的最大直径变量，在递归过程中不断更新最大直径
     * */
    public int diameterOfBinaryTree(TreeNode root) {
        maxDiameter = 0; // 初始化
        getHeight(root);
        return maxDiameter;
    }

    // 修改getHeight方法，在计算高度的同时更新最大直径
    public int getHeight(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = getHeight(root.left);
        int rightHeight = getHeight(root.right);

        // 更新通过当前节点的直径（左子树高度+右子树高度）
        maxDiameter = Math.max(maxDiameter, leftHeight + rightHeight);

        // 返回当前节点的高度
        return Math.max(leftHeight, rightHeight) + 1;
    }
}
