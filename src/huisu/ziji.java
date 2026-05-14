package huisu;

import java.util.ArrayList;
import java.util.List;

public class ziji {

    public static void main(String[] args) {
        int[] nums = {1,2,3};
        System.out.println(subsets(nums));
    }



    /*
    * 按照树形结构会好理解点
    * */
    public static List<List<Integer>> subsets(int[] nums){
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        result.add(new ArrayList<>());
        if (nums == null) {
            return result;
        }
        int index = 0;
        getziji(nums, index,list, result);
        return result;
    }

    private static void getziji(int[] nums, int index,List<Integer> list, List<List<Integer>> result) {
        for (int i = index; i < nums.length; i++) {
            list.add(nums[i]);
            result.add(new ArrayList<>(list));
            getziji(nums, i + 1,list, result);
            //移除指定位置的元素，回溯
            list.remove(list.size() - 1);
        }
    }
}
