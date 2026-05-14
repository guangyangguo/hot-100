package erfenchazhao;

public class sousuocharuweizhi {

    public static void main(String[] args) {
        int[] nums = {1,3};
        int target = 2;
        int index = search(nums,target);
        System.out.println(index);
    }


    /*
    * 经典二分查找，注意边界的处理！！！
    * */
    public static int search(int[] nums,int target){
        int right = nums.length;
        int left = 0;
        while (left < right){
            int mid = left + (right - left) / 2;
            if (nums[mid] == target){
                return mid;
            }else if (nums[mid] < target){
                left = mid + 1;
            }else {
                right = mid;
            }
        }
        return left;
    }
}
