package tulun;

public class daoyushuliang {

    public static void main(String[] args) {
        char[][] grid = {
                {'1','1','1','1','0'},
                {'1','1','0','1','0'},
                {'1','1','0','0','1'},
                {'0','0','1','0','0'}
        };
        int i = numIslands(grid);
        System.out.println(i);
    }



    /*
    * 递归解，递归调用，每次找到一个岛屿，岛屿数量加1，并把岛屿的其他部分变成0（水）
    * */
    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int result = 0;

        // 遍历整个网格
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                // 发现陆地时，进行DFS标记整片岛屿
                if (grid[i][j] == '1') {
                    result++;           // 岛屿数量加1
                    dfs(grid, i, j);    // 标记整片岛屿
                }
            }
        }

        return result;
    }

    // 深度优先搜索，将相连的陆地标记为已访问
    private static void dfs(char[][] grid, int i, int j) {
        // 边界检查和终止条件
        if (i < 0 || i >= grid.length || j < 0 || j >= grid[i].length || grid[i][j] == '0') {
            return;
        }

        // 标记当前陆地为已访问
        grid[i][j] = '0';

        // 递归搜索四个方向
        dfs(grid, i + 1, j);  // 下
        dfs(grid, i - 1, j);  // 上
        dfs(grid, i, j + 1);  // 右
        dfs(grid, i, j - 1);  // 左
    }

}
