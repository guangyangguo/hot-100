package erfenchazhao;

public class sousuoxuanzhuanpaixushuzu {
    public static void main(String[] args) {
        System.out.println(11);
    }



    /*
    * 就是判断nums中是否存在target，有就返回下标，没有就返回-1。但是要求时间复杂度是O(logn)，即不能简单的用for循环解决
    * 思路就是target的判断只能在有序的数组中查找，而通过mid拆分的两边必定一边有序，一边无序，对于无序一侧则再进行拆分，循环往复即可
    * */
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            // 找到目标值，直接返回
            if (nums[mid] == target) {
                return mid;
            }

            // 判断左半部分是否有序
            if (nums[left] <= nums[mid]) {
                // 左半部分有序
                if (nums[left] <= target && target < nums[mid]) {
                    // target在左半部分
                    right = mid - 1;
                } else {
                    // target在右半部分
                    left = mid + 1;
                }
            } else {
                // 右半部分有序
                if (nums[mid] < target && target <= nums[right]) {
                    // target在右半部分
                    left = mid + 1;
                } else {
                    // target在左半部分
                    right = mid - 1;
                }
            }
        }
        // 未找到目标值
        return -1;
    }

}
