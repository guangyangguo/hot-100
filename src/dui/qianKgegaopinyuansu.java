package dui;

import java.util.*;

public class qianKgegaopinyuansu {

    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,3};
        int[] res = topKFrequent(nums,2);
        for (int i = 0; i < res.length; i++) {
            System.out.println(res[i]);
        }
    }


    /*
    *时间短一点
    * */
    public static int[] topKFrequent(int[] nums, int k) {
        // 1. 统计频率: O(n)
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // 2. 使用大小为k的最小堆: O(n log k)、小顶堆
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap =
                new PriorityQueue<>((a, b) -> a.getValue() - b.getValue());

        //按升序将键值对添加到最小堆中，保持堆大小不超过k，当超过k时，移除堆顶的元素
        for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
            minHeap.offer(entry);
            if (minHeap.size() > k) {
                minHeap.poll(); // 移除频率最小的元素
            }
        }

        // 3. 构建结果数组: O(k)
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            res[i] = minHeap.poll().getKey();
        }

        return res;
    }



    /*
    * 好理解
    * */
    public static int[] topKFrequent1(int[] nums,int k){
        int[] res = new int[k];
        Map<Integer,Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!mp.containsKey(nums[i])){
                mp.put(nums[i],1);
            }else {
                mp.put(nums[i],mp.get(nums[i])+1);
            }
        }
        // 将键值对转换为数组并按频率降序排序
        Map.Entry<Integer, Integer>[] entries = mp.entrySet().toArray(new Map.Entry[0]);
        //优化:这里的可以不用对全部数组排序，仅维护前K个元素即可
        Arrays.sort(entries, (a, b) -> b.getValue() - a.getValue());

        // 提取前k个高频元素
        for (int i = 0; i < k; i++) {
            res[i] = entries[i].getKey();
        }

        return res;
    }



    public static int[] topKFrequent2(int[] nums,int k){
        // 1. 统计频率: O(n)
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // 使用Stream API获取前k个高频元素
        return freqMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())//按Map.entry的value进行降序排序（reversed是降序，默认是升序）
                .limit(k)//只保留前 k 个高频元素
                .mapToInt(Map.Entry::getKey)//将 Stream<Map.Entry<Integer, Integer>> 转换为 IntStream，提取每个键值对的键
                .toArray();

    }
}
