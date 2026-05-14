package putongshuzu;

public class queshidediyigezhengshu {

    public static void main(String[] args) {
        int[] nums = {1,2,0};
        int[] nums1 = {3,4,-1,1};
        int[] nums2 = {1,2,3};
        System.out.println(firstMissingPostive2(nums1));
    }

    /*
    * 空间换时间。还是好理解的，重点是对于数组大小的处理，
    * 1. 如果最大值大于数组长度，只需要创建长度+1大小的数组就够了
    * 2. 如果最大值小于等于数组长度，正常情况下创建max+2大小的数组
    * */
    public static int firstMissingPostive(int[] nums){
        // 处理空数组的情况
        if (nums == null || nums.length == 0) {
            return 1;
        }
        int max = nums[0];
        // 找到数组中的最大值
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }
        // 如果最大值小于等于0，说明没有正整数
        if (max <= 0) {
            return 1;
        }

        // 防止整数溢出，限制数组大小，重点！！！
        int arraySize;
        if (max > nums.length) {
            // 如果最大值大于数组长度，只需要创建长度+1大小的数组就够了
            arraySize = nums.length + 1;
        } else {
            // 正常情况下创建max+2大小的数组
            arraySize = max + 2;
        }

        // 创建临时数组，索引代表正整数，值代表是否存在
        int[] temp = new int[arraySize];
        // 标记存在的正整数
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0 && nums[i] < temp.length) {  // 添加边界检查
                temp[nums[i]] = 1;
            }
        }
        // 从1开始查找第一个不存在的正整数
        for (int i = 1; i < temp.length; i++) {
            if (temp[i] == 0) {
                return i;
            }
        }
        // 这句运行不到，但是编译器要求有返回值，所以加上
        return temp.length - 1;
    }



    /*
    * 原地哈希
    * */
    public static int firstMissingPostive1(int[] nums) {
        int n = nums.length;
        // 第一步：将所有非正数和大于n的数替换为n+1
        for (int i = 0; i < n; i++) {
            if (nums[i] <= 0 || nums[i] > n) {
                nums[i] = n + 1;
            }
        }
        // 第二步：使用数组下标作为哈希表标记存在性
        for (int i = 0; i < n; i++) {
            int num = Math.abs(nums[i]);
            if (num <= n) {
                nums[num - 1] = -Math.abs(nums[num - 1]);
            }
        }
        // 第三步：找到第一个正数的位置
        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                return i + 1;
            }
        }
        return n + 1;
    }



    /*
    * 置换法
    * */
    public static int firstMissingPostive2(int[] nums) {
        int n = nums.length;
        // 将每个数字放到它应该在的位置上
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                // 交换 nums[i] 和 nums[nums[i] - 1]
                int temp = nums[nums[i] - 1];
                nums[nums[i] - 1] = nums[i];
                nums[i] = temp;
            }
        }
        // 查找第一个不在正确位置的数字
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }



}
