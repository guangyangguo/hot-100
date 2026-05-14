package jiqiao;

import java.util.HashMap;
import java.util.Map;

public class xunzhaochongfushu {

    public static void main(String[] args) {
        System.out.println(11);
    }



    /*
    * Floyd 判圈算法(最优解),就是找环形链表的入口
    * */
    public static int findDuplicate(int[] nums) {
        // 快慢指针初始化
        int slow = nums[0];
        int fast = nums[0];

        slow = nums[slow];
        fast = nums[nums[fast]];

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[nums[fast]];
        }

        // 第二阶段：找到环的入口（重复数字）
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }



    /*
    * 时间复杂度太高
    * */
    public static int findDuplicate1(int[] nums){
        Map<Integer,Integer> map = new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        for(int num:nums){
            if(map.get(num)>1){
                return num;
            }
        }
        return 0;
    }
}
