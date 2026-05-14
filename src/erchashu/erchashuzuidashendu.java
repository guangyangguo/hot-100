package erchashu;

public class erchashuzuidashendu {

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
   * 递归求高度
   * */
   public int getheight(TreeNode root){
        if (root == null){
            return 0;
        }
        int leftHeight = getheight(root.left);
        int rightHeight = getheight(root.right);
        return Math.max(leftHeight,rightHeight) + 1;
   }

}
