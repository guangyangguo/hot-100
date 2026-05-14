package erchashu;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.List;

public class erchashuzhankaiweilianbiao {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1, new TreeNode(2,new TreeNode(3), new TreeNode(4)), new TreeNode(5,null,new TreeNode(6)));
        flatten(root);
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
    * 最直观的方法，存储元素，构建新的链表
    * */
    public static void flatten(TreeNode root) {
        if (root == null){
            return;
        }
        List<Integer> list = new ArrayList<>();
        getTree(root, list);
        TreeNode node = root;
        //确保后续的链表只有右子树
        node.left = null;
        //根节点无需处理，所以直接从索引1开始
        for (int i = 1; i < list.size(); i++) {
            Integer val = list.get(i);
            node.right = new TreeNode(val);
            node = node.right;
        }
    }
    private static void getTree(TreeNode root, List<Integer> list) {
        if (root == null){
            return;
        }
        list.add(root.val);
        getTree(root.left, list);
        getTree(root.right, list);
    }




    /*
    * 原地展开，O(1)空间复杂度，时间复杂度O(n)
    * */
    public static void flatten1(TreeNode root) {
        TreeNode current = root;
        while (current != null) {
            if (current.left != null) {
                // 找到左子树的最右节点
                TreeNode rightmost = current.left;
                while (rightmost.right != null) {
                    rightmost = rightmost.right;
                }
                // 将右子树接到左子树的最右节点后面
                rightmost.right = current.right;
                // 将左子树移到右子树位置
                current.right = current.left;
                current.left = null;
            }
            current = current.right;
        }
    }



}
