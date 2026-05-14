package zhan;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class zhuzhuangtuzhongdezuidajuxing {

    public static void main(String[] args) {
        int[] heights = {2,1,5,6,2,3};
        System.out.println(new zhuzhuangtuzhongdezuidajuxing().largestRectangleArea(heights));
    }

    public int largestRectangleArea(int[] heights) {
        Stack<Integer> stack = new Stack<>();
        //！！！需要在height的首尾加上0，是为了应对height本身就是单调递减的情况！！！
        List<Integer> list = new ArrayList<>();
        list.add(0);
        for (int i = 0; i < heights.length; i++) {
            list.add(heights[i]);
        }
        list.add(0);
        heights = list.stream().mapToInt(Integer::intValue).toArray();
        int res = 0;
        for (int i = 0; i < heights.length; i++) {
            //注意这里维护的是单调递减栈，所以当当前遍历元素小于等于栈顶元素的时候才进行操作
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]){
                //弹出的是需要处理的元素的索引
                Integer idnex = stack.pop();
                if (stack.isEmpty()){
                    break;
                }
                Integer leftmin = stack.peek();
                int height = heights[idnex];
                int width = i - leftmin - 1;
                res = Math.max(res, height * width);
            }
            stack.push(i);
        }
        return res;
    }
}
