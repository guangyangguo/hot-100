package shuangzhizhen;

public class chengshuirongqi {
    public static void main(String[] args) {
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.println(maxArea(height));
    }


    /*
     * 双指针解法 - 时间复杂度 O(n)
     * 两边指针,指针从两边往中间靠
     */
    public static int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int max = 0;
        while (left < right){
            int chang = right - left;
            int kuan = Math.min(height[left],height[right]);
            int area = kuan * chang;
            max = Math.max(max,area);
            if(height[left] < height[right]){
                left++;
            }else {
                right--;
            }
        }
        return max;
    }


    /*
    * 暴力(超时)
    * */
    public static int maxArea1(int[] height){
        int len = height.length;
        int chang,kuan,max = 0;
        for (int i = 0; i < len; i++) {
            for (int j = i+1; j < len; j++) {
                chang = j-i;
                kuan = Math.min(height[i],height[j]);
                max = Math.max(max,chang * kuan);
            }
        }
        return max;
    }
}
