package huisu;

public class dancisousuo {
    public static void main(String[] args) {
        char[][] board = {
                {'A','B','C','E'},
                {'S','F','C','S'},
                {'A','D','E','E'}
        };
        String word = "ABCCED";
        System.out.println(exists(board, word));
    }




    /*
    * index表示当前需要匹配的word中字符的索引
    * row，col表示当前在board中的索引
    * visited表示当前位置是否被访问过
    *
    * 打断点自己调试，观察递归调用过程
    * */
    public static boolean exists(char[][] board,String word){
        int index = 0;
        int row = 0;
        int col = 0;
        boolean[][] visited = new boolean[board.length][board[0].length];

        // 尝试每个位置作为起点
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (backtrack(board, word, 0, i, j, visited)) {
                    return true; // 找到就立即返回
                }
            }
        }
        return false;
    }

    private static boolean backtrack(char[][] board, String word, int index, int row, int col, boolean[][] visited){
        // 边界检查
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }

        // 检查是否已访问或字符不匹配
        if (visited[row][col] || board[row][col] != word.charAt(index)) {
            return false;
        }

        // 如果已经匹配到最后一个字符，说明找到了
        if (index == word.length() - 1) {
            return true;
        }

        // 标记当前位置已访问
        visited[row][col] = true;

        // 向四个方向探索
        boolean found = backtrack(board, word, index + 1, row - 1, col, visited) ||
                backtrack(board, word, index + 1, row + 1, col, visited) ||
                backtrack(board, word, index + 1, row, col - 1, visited) ||
                backtrack(board, word, index + 1, row, col + 1, visited);

        // 回溯，恢复状态
        visited[row][col] = false;

        return found;
    }


}
