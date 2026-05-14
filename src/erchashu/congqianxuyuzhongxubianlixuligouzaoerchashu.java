package erchashu;

import java.util.HashMap;
import java.util.Map;

public class congqianxuyuzhongxubianlixuligouzaoerchashu {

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


    private static Map<Integer, Integer> inorderMap;
    private static int preorderIndex; // 需要跟踪当前处理到前序数组的哪个位置

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        // 初始化中序遍历的值到索引的映射
        inorderMap = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderMap.put(inorder[i], i);
        }

        preorderIndex = 0;
        return buildTreeHelper(preorder, 0, inorder.length - 1);
    }

    private static TreeNode buildTreeHelper(int[] preorder, int inorderStart, int inorderEnd) {
        // 递归终止条件
        if (inorderStart > inorderEnd) {
            return null;// 子树为空的情况
        }

        // 前序遍历中的当前节点就是根节点
        int rootVal = preorder[preorderIndex];// 必须是后置递增，确保左子树构建时索引已更新
        preorderIndex++;
        TreeNode root = new TreeNode(rootVal);

        // 在中序遍历中找到根节点的位置
        int rootIndex = inorderMap.get(rootVal);

        // 递归构建左子树和右子树
        root.left = buildTreeHelper(preorder, inorderStart, rootIndex - 1);
        root.right = buildTreeHelper(preorder, rootIndex + 1, inorderEnd);

        return root;
    }

}
