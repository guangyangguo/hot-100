package tulun;

import java.util.*;

public class kechengbiao {

    public static void main(String[] args) {
        int numCourses = 2;
        int[][] prerequisites = {{1,0},{0,1}};
        System.out.println(canFinish(numCourses, prerequisites));
    }

    /*
    * BFS拓扑排序
    *  1. 计算每门课程的入度
    *  2. 将入度为0的课程加入队列
    *  3. 依次取出课程，减少其后续课程的入度
    *  4. 最终判断处理的课程数是否等于总课程数
    * */
    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        // 构建邻接表和入度数组
        List<Integer>[] graph = new ArrayList[numCourses];
        int[] indegree = new int[numCourses];
        // 初始化邻接表
        for (int i = 0; i < numCourses; i++) {
            graph[i] = new ArrayList<>();
        }
        // 构建图和计算入度
        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0];      // 后续课程
            int preCourse = prerequisite[1];   // 前置课程
            graph[preCourse].add(course);      // 添加边
            indegree[course]++;                // 增加入度
        }
        // BFS拓扑排序
        Queue<Integer> queue = new LinkedList<>();
        // 将所有入度为0的课程加入队列
        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }
        int count = 0; // 已处理的课程数
        // BFS过程
        while (!queue.isEmpty()) {
            int currentCourse = queue.poll();
            count++;
            // 遍历当前课程的所有后续课程
            for (int nextCourse : graph[currentCourse]) {
                indegree[nextCourse]--; // 减少后续课程的入度
                if (indegree[nextCourse] == 0) {
                    queue.offer(nextCourse); // 入度为0时加入队列
                }
            }
        }
        // 如果处理的课程数等于总课程数，说明可以完成所有课程
        return count == numCourses;
    }




    /*
    * DFS环检测
    * 1. 使用visited数组记录访问状态（0-未访问，1-正在访问，2-已完成）
    * 2. DFS过程中如果遇到正在访问的节点，说明存在环路
    * */
    public static boolean canFinish1(int numCourses, int[][] prerequisites) {
        // 构建邻接表
        List<Integer>[] graph = new ArrayList[numCourses];
        for (int i = 0; i < numCourses; i++) {
            graph[i] = new ArrayList<>();
        }
        for (int[] prerequisite : prerequisites) {
            int course = prerequisite[0];
            int preCourse = prerequisite[1];
            graph[preCourse].add(course);
        }
        // 0: 未访问, 1: 正在访问(在当前DFS路径中), 2: 已完成访问
        int[] visited = new int[numCourses];
        // 对每个未访问的节点进行DFS
        for (int i = 0; i < numCourses; i++) {
            if (visited[i] == 0) {
                if (hasCycle(graph, visited, i)) {
                    return false; // 存在环，无法完成课程
                }
            }
        }
        return true; // 无环，可以完成所有课程
    }
    private static boolean hasCycle(List<Integer>[] graph, int[] visited, int course) {
        // 如果当前节点正在访问中，说明存在环
        if (visited[course] == 1) {
            return true;
        }
        // 如果已经访问完成，直接返回false
        if (visited[course] == 2) {
            return false;
        }
        // 标记为正在访问
        visited[course] = 1;
        // 递归访问所有邻接节点
        for (int nextCourse : graph[course]) {
            if (hasCycle(graph, visited, nextCourse)) {
                return true;
            }
        }
        // 标记为访问完成
        visited[course] = 2;
        return false;
    }
}
