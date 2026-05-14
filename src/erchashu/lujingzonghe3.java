package erchashu;

public class lujingzonghe3 {

    public static void main(String[] args) {
        System.out.println(11);
    }



    public static class TreeNode {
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
    * 好题，多种知识点的综合应用
    * 1. 递归遍历树的每个节点
    * 2. 对于每个节点，以该节点为路径起始点，向下递归计算路径和
    * 3. 累加所有符合条件的路径数量
    * */
    public static int pathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return 0;
        }
        return getDfs(root, targetSum) + pathSum(root.left, targetSum) + pathSum(root.right, targetSum);

    }
    private static int getDfs(TreeNode root, long targetSum) {
        if (root == null) {
            return 0;
        }

        int count = 0;
        if (root.val == targetSum) {
            count = 1; // 找到一条路径，但不立即返回
        }
        // 继续在左右子树中寻找路径并累加结果
        count += getDfs(root.left, targetSum - root.val);
        count += getDfs(root.right, targetSum - root.val);

        return count;
    }


}
