package erchashu;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class erchashudecengxubianli {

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


//    层序遍历本质上是广度优先搜索（BFS）的一种实现方式。
//    你可以使用一个队列（Queue）来辅助实现，Java 中可以使用 LinkedList 作为队列
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();

        // 处理空树情况
        if (root == null) {
            return result;
        }

        // 使用队列存储节点，而不是节点值
        Queue<TreeNode> queue = new LinkedList<>();
        //根节点入队
        queue.offer(root);

        // 层序遍历主循环
        while (!queue.isEmpty()) {
            int levelSize = queue.size();  // 当前层的节点数
            List<Integer> currentLevel = new ArrayList<>();

            // 处理当前层的所有节点
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();  // 取出队首节点
                currentLevel.add(node.val);    // 记录节点值

                // 将子节点加入队列
                if (node.left != null) {
                    queue.offer(node.left);
                }
                if (node.right != null) {
                    queue.offer(node.right);
                }
            }

            result.add(currentLevel);  // 将当前层结果加入最终结果
        }

        return result;
    }


}
