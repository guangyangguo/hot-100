package erchashu;

public class erchashuzhongdezuidalujinghe {

    private static int maxresult;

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
    * （hard）和二叉树的直径那道题有点像，只不过那个是求长度，这个是求路径和
    * */
    public static int maxPathSum(TreeNode root){
        maxresult = Integer.MIN_VALUE;  // 修改初始值
        maxPathGain(root);
        return maxresult;
    }

    private static int maxPathGain(TreeNode root) {
        if (root == null) {  // 添加递归终止条件
            return 0;
        }

        int left = maxPathGain(root.left);   // 递归计算左子树
        int right = maxPathGain(root.right); // 递归计算右子树

        //子树贡献（指的是和，而非单一节点）为负数，则取0
        int leftmax = Math.max(left, 0);
        int rightmax = Math.max(right, 0);

        // 更新全局最大路径和
        maxresult = Math.max(maxresult, root.val + leftmax + rightmax);

        // 返回从当前节点向下延伸的最大路径和
        return root.val + Math.max(leftmax, rightmax);
    }


}
