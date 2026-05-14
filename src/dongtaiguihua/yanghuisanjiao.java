package dongtaiguihua;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class yanghuisanjiao {

    public static void main(String[] args) {
        System.out.println(generate(5));
    }



    /*
    * 标准dp
    * */
    public static List<List<Integer>> generate(int numRows){
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                // 边界条件：首位都是1
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    // 状态转移：当前值 = 上一行相邻两数之和
                    List<Integer> prevRow = res.get(i - 1);
                    row.add(prevRow.get(j - 1) + prevRow.get(j));
                }
            }
            res.add(row);
        }
        return res;
    }



    /*
    * 自己解的(也是dp)
    * */
    public static List<List<Integer>> generate1(int numRows){
        List<List<Integer>> res = new ArrayList<>();
        if (numRows == 1) {
            return List.of(List.of(1));
        }
        if (numRows == 2){
            return List.of(List.of(1), List.of(1,1));
        }
        res.add(List.of(1));
        res.add(List.of(1,1));
        for (int i = 3; i <= numRows; i++) {
            int[] row = new int[i];
            row[0] = 1;
            for (int j = 1; j < i -1; j++) {
                List<Integer> list = res.get(i - 2);
                row[j] = list.get(j - 1) + list.get(j);
            }
            row[i-1] = 1;
            res.add(Arrays.stream(row).boxed().toList());
        }
        return res;
    }
}