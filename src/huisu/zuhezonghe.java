package huisu;

import java.util.ArrayList;
import java.util.List;

public class zuhezonghe {

    public static void main(String[] args) {
        int[] candidates = {2,3,6,7};
        int target = 7;
        List<List<Integer>> result = combinationSum(candidates, target);
        System.out.println(result);
    }


    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        getresult(candidates, target, result,list,0,0);
        return result;
    }


    private static void getresult(int[] candidates, int target, List<List<Integer>> result,
                                  List<Integer> list, int index, int sum) {
        if (sum == target) {
            result.add(new ArrayList<>(list));
            return;
        }
        if (sum > target) {
            return;
        }
        // 从 index 开始遍历，而不是从 0 开始
        for (int i = index; i < candidates.length; i++) {
            list.add(candidates[i]);
            // 递归时传入 i 而不是 i+1，允许重复使用同一元素
            getresult(candidates, target, result, list, i, sum + candidates[i]);
            list.remove(list.size() - 1);
        }
    }


}
