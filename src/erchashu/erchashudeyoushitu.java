package erchashu;

import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class erchashudeyoushitu {

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,new TreeNode(2,new TreeNode(4,new TreeNode(5),null),null),new TreeNode(3));
        List<Integer> list = rightSideView(root);
        System.out.println(list);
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
    * 深度优先搜索(DFS)解法
    * */
    public static List<Integer> rightSideView(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        getRight(root, list, 0);
        return list;
    }

    public static void getRight(TreeNode root, List<Integer> list, int level) {
        if (root == null) {
            return;
        }

        // 如果当前层级还没有添加过节点，则添加当前节点（因为是先右后左）
        if (level == list.size()) {
            list.add(root.val);
        }

        // 先遍历右子树，再遍历左子树
        getRight(root.right, list, level + 1);
        getRight(root.left, list, level + 1);
    }


    /*
    * 广度优先搜索(BFS)
    * */
    public static List<Integer> rightSideView1(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null){
            return result;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                // 取每层最后一个节点
                if (i == size - 1) {
                    result.add(node.val);
                }
                //这里的顺序不可颠倒，必须先添加左子树，再添加右子树，因为是从右往左遍历
                //左右仅有一个的不用说，直接添加即可
                //左右都存在的时候，左边先入队，右边后入队，这时size-1=1。i=0，先弹出左边(舍弃)，i=1，弹出右边(添加)
                if (node.left != null){
                    queue.offer(node.left);
                }
                if (node.right != null){
                    queue.offer(node.right);
                }
            }
        }
        return result;
    }


}
