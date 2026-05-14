package putongshuzu;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class hebingqujian {
    public static void main(String[] args) {
        int[][] intervals = {{1,4},{0,2},{3,5}};
        int[][] result = merge(intervals);
        for (int[] ints : result) {
            for (int i = 0; i < ints.length; i++) {
                System.out.println(ints[i]);
            }
        }
    }



    /*
    * 能理解，但需细品
    * */
    public static int[][] merge(int[][] intervals) {
        if (intervals.length <= 1) {
            return intervals;
        }
        // 按区间起始位置排序
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        // 使用List存储结果，动态调整大小
        List<int[]> merged = new ArrayList<>();

        // 添加第一个区间作为初始区间
        merged.add(intervals[0]);

        // 从第二个区间开始遍历
        for (int i = 1; i < intervals.length; i++) {
            // 获取结果集中最后一个区间
            int[] lastInterval = merged.get(merged.size() - 1);
            int[] currentInterval = intervals[i];

            // 判断是否重叠：lastInterval的结束位置 >= currentInterval的起始位置
            if (lastInterval[1] >= currentInterval[0]) {
                // 合并区间：更新lastInterval的结束位置为两者较大值
                lastInterval[1] = Math.max(lastInterval[1], currentInterval[1]);
            } else {
                // 不重叠，直接添加当前区间到结果集
                merged.add(currentInterval);
            }
        }
        // 将List转换为数组返回
        return merged.toArray(new int[merged.size()][]);
    }

}
