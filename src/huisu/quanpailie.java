package huisu;

import java.util.ArrayList;
import java.util.List;

public class quanpailie {

    public static void main(String[] args) {
        System.out.println(11);
    }




    /*
    * 回溯解决，不是很懂
    * */
    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums, list, used, result);
        return result;
    }

    private static void backtrack(int[] nums, List<Integer> list,
                                  boolean[] used, List<List<Integer>> result) {
        // 终止条件
        if (list.size() == nums.length) {
            result.add(new ArrayList<>(list));
            return;
        }

        // 选择列表
        for (int i = 0; i < nums.length; i++) {
            if (!used[i]) {
                // 做选择
                list.add(nums[i]);
                used[i] = true;
                // 递归
                backtrack(nums, list, used, result);
                // 撤销选择
                list.remove(list.size() - 1);
                used[i] = false;
            }
        }
    }

}
