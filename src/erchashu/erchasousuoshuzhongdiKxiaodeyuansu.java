package erchashu;

import java.util.ArrayList;
import java.util.List;

public class erchasousuoshuzhongdiKxiaodeyuansu {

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

    public static int kthSmallest(TreeNode root,int k){
        List<Integer> list = new ArrayList<>();
        getTree(root, list);
        return list.get(k-1);
    }



    /*
    * 取巧解题，中序遍历二叉搜索树即可得到一个有序数组
    * */
    public static int kthSmallest1(TreeNode root,int k){
        List<Integer> list = new ArrayList<>();
        getTree(root, list);
        return list.get(k-1);
    }
    public static void getTree(TreeNode root, List<Integer> list){
        if (root == null){
            return;
        }
        getTree(root.left,list);
        list.add(root.val);
        getTree(root.right,list);
    }
}
