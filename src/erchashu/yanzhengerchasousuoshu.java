package erchashu;

import java.util.ArrayList;
import java.util.List;

public class yanzhengerchasousuoshu {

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
    * 递归解题
    * */
    public static boolean isValidBST(TreeNode root){
        return isValidBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
    public static boolean isValidBST(TreeNode node, long lower, long upper) {
        if (node == null) {
            return true;
        }
        if (node.val <= lower || node.val >= upper) {
            return false;
        }
        return isValidBST(node.left, lower, node.val) && isValidBST(node.right, node.val, upper);
    }


    /*
    * 取巧解题，中序遍历二叉搜索树，结果是一个有序数组
    * */
    public static boolean isValidBST1(TreeNode root){
        List<Integer> list = new ArrayList<>();
        getTree(root, list);
        for (int i = 1; i < list.size(); i++) {
            if (list.get(i) <= list.get(i - 1)){
                return false;
            }
        }
        return true;
    }
    private static void getTree(TreeNode root, List<Integer> list) {
        if (root == null){
            return;
        }
        getTree(root.left,list);
        list.add(root.val);
        getTree(root.right,list);
    }
}
