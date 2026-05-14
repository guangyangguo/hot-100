package lianbiao;

public class liangliangjiaohuanlianbiaozhongdejiedian {

    public static void main(String[] args) {
        ListNode l1 = new ListNode(1,new ListNode(2,new ListNode(3,new ListNode(4))));
        swapPairs(l1);
    }


    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /*
    * 递归实现
    * */
    public static ListNode swapPairs(ListNode head) {
        // 递归终止条件
        if (head == null || head.next == null) {
            return head;
        }

        // 获取第二个节点
        ListNode second = head.next;
        // 递归处理剩余节点
        ListNode remaining = swapPairs(second.next);

        // 交换两个节点
        second.next = head;
        head.next = remaining;

        // 返回新的头节点
        return second;
    }



    /*
    * 迭代实现
    * */
    public static ListNode swapPairs1(ListNode head) {
        // 创建虚拟头节点，简化边界处理
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // 当剩余节点数>=2时继续交换
        while (prev.next != null && prev.next.next != null) {
            // 定义要交换的两个节点
            ListNode first = prev.next;
            ListNode second = prev.next.next;

            // 执行交换操作
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // 移动指针到下一对节点前的位置
            prev = first;
        }

        // 返回新的头节点
        return dummy.next;
    }


}
