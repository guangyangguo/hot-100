package erfenchazhao;

public class zaipaixushuzuzhongchazhaoyuansudediyihezuihouyigeweizhi {
    public static void main(String[] args) {
        int[] nums = {2,2};
        int[] res = searchRange(nums,2);
        System.out.println(res[0]);
        System.out.println(res[1]);
    }


    /*
    * 核心思想还是二分
    * */
    public static int[] searchRange(int[] nums,int target){
        int res[] = new int[]{-1,-1};
        int left = 0;
        int right = nums.length;
        while (left < right){
            int mid = left + (right - left) / 2;
            if (nums[mid] <  target){
                left = mid + 1;
            } else if (nums[mid] > target) {
                right = mid;
            }else if (nums[mid] == target){
                //这里已经找到目标值了，所以直接交换边界以便for循环后直接结束(因为数组是有序的，不存在跳跃的target值)
                int temp = left;
                left = right;
                right = temp;
                res[0] = mid;
                res[1] = mid;
                for (int i = mid-1;i > 0;i--){
                    if (nums[i] == target){
                        res[0] = i;
                    }else {
                        break;
                    }
                }
                for (int i = mid+1;i < nums.length;i++){
                    if (nums[i] == target){
                        res[1] = i;
                    }else {
                        break;
                    }
                }
            }
        }
        return  res;
    }
}
