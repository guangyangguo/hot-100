package erchashu;

public class fanzhuanerchashu {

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
    * 递归交换左右子树
    * */
    public static TreeNode invertTree(TreeNode root) {
        if (root == null){
            return null;
        }
        if (root.left != null || root.right != null){
            TreeNode temp = root.left;
            root.left = root.right;
            root.right = temp;
        }
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }

}
