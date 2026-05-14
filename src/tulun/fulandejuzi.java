package tulun;

import java.util.Queue;

public class fulandejuzi {
    public static void main(String[] args) {
        System.out.println(11);
    }




    /*
    * 多看，多理解
    * */
    public static int orangesRotting(int[][]  grid){
        int length = grid.length;
        int freshOranges = 0;
        int minutes = 0;
        Queue<int[]> queue = new java.util.LinkedList<>();
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j] == 2) {
                    queue.offer(new int[]{i, j});
                }else if (grid[i][j] == 1){
                    freshOranges++;
                }
            }
        }
        if (freshOranges == 0) {
            return 0;
        }


        // 四个方向：上、下、左、右
        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

        // BFS过程
        while (!queue.isEmpty() && freshOranges > 0) {
            int size = queue.size();
            minutes++;

            // 处理当前层的所有腐烂橘子
            for (int i = 0; i < size; i++) {
                int[] current = queue.poll();
                int x = current[0];
                int y = current[1];

                // 检查四个方向
                for (int[] dir : directions) {
                    int newX = x + dir[0];
                    int newY = y + dir[1];

                    // 检查边界和是否为新鲜橘子
                    if (newX >= 0 && newX < length && newY >= 0 && newY < grid[newX].length && grid[newX][newY] == 1) {
                        grid[newX][newY] = 2;  // 感染新鲜橘子
                        freshOranges--;        // 新鲜橘子减少
                        queue.offer(new int[]{newX, newY});  // 加入队列用于下一轮感染
                    }
                }
            }
        }
        if (freshOranges > 0){
            return -1;
        }
        return minutes;
    }

}
