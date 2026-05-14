package erchashu;

import java.util.ArrayList;
import java.util.List;

public class erchashudezhongxubianli {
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
    * 递归解题
    * */
    public static List<Integer> inorderTraversal(TreeNode root){
        List<Integer> list = new ArrayList<>();
        getTree(root, list);
        return list;
    }


    /*
    * 切换前序或者后序仅需修改getTree()方法的调用顺序即可
    * */
    private static void getTree(TreeNode root, List<Integer> list) {
        if (root == null){
            return;
        }
        getTree(root.left,list);
        list.add(root.val);
        getTree(root.right,list);
    }

}
