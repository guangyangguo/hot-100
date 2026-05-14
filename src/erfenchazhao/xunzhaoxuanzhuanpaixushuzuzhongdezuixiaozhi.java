package erfenchazhao;

public class xunzhaoxuanzhuanpaixushuzuzhongdezuixiaozhi {

    public static void main(String[] args) {
        int[] nums = {4,5,6,7,0,1,2};
        int[] nums2 = {3,4,5,1,2};
        int[] nums3 = {3,1,2};
        int res = findMin(nums3);
        System.out.println(res);
    }



    /*
    * 与搜索旋转排序数组的思路一样，就是判断nums[mid]和nums[right]的大小关系，来判断最小值在哪一侧
    * */
    public static int findMin(int[] nums) {
        if (nums.length == 1) {
            return nums[0];
        }

        int left = 0;
        int right = nums.length - 1;

        // 如果数组没有旋转
        if (nums[right] > nums[left]) {
            return nums[left];
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            // 如果中间元素大于右端元素，说明最小值在右半部分，在无序那侧
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                // 否则最小值在左半部分（包括mid）
                right = mid;
            }
        }

        return nums[left];
    }

}
