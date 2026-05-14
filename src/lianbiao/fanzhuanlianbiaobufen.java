package lianbiao;

public class fanzhuanlianbiaobufen {
    public static void main(String[] args) {
        // 测试头插法
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode reversedHead = reverseListpart(head,2);
        // 打印反转后的链表
        while (reversedHead != null) {
            System.out.print(reversedHead.val + " ");
            reversedHead = reversedHead.next;
        }
        System.out.println("\n");

        ListNode head1 = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode listNode = reverseFromPosition(head1, 2, 2);
        while (listNode != null) {
            System.out.print(listNode.val + " ");
            listNode = listNode.next;
        }
    }


     public static class ListNode {
         int val;
         ListNode next;
         ListNode() {}
         ListNode(int val) { this.val = val; }
         ListNode(int val, ListNode next) { this.val = val; this.next = next; }
     }


    /*
     * 翻转链表的前k个节点
     * */
    public static ListNode reverseListpart(ListNode head,int k) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode prev = null;    // 指向前一个节点
        ListNode current = head; // 指向当前节点
        ListNode tail = head; // 指向当前节点
        ListNode next = null;    // 指向下一个节点

        while (current != null && k-- > 0) {
            // 保存下一个节点
            next = current.next;
            // 反转当前节点的指针方向
            current.next = prev;
            // 移动指针
            prev = current;
            current = next;
        }
        // 将前半部分的翻转结果与后半部分连接起来
        tail.next = next;
        // prev成为新的头节点
        return prev;
    }



    /**
     * 从指定位置开始翻转指定个数的节点
     * @param head 链表头节点
     * @param start 起始位置（从1开始计数）
     * @param count 翻转节点个数
     * @return 翻转后的链表头节点
     */
    public static ListNode reverseFromPosition(ListNode head, int start, int count) {
        if (head == null || count <= 1 || start < 1) {
            return head;
        }

        // 创建哑节点简化头节点处理
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        // 找到起始位置的前一个节点
        ListNode prevStart = dummy;
        for (int i = 1; i < start; i++) {
            if (prevStart.next == null) {
                return head;
            }
            prevStart = prevStart.next;
        }

        // 翻转指定个数的节点
        ListNode subHead = prevStart.next;
        ListNode prev = null;
        ListNode current = subHead;
        ListNode next = null;

        // 翻转count个节点
        for (int i = 0; i < count && current != null; i++) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        // 重新连接链表
        prevStart.next = prev;  // 连接前半部分和翻转部分的新头
        subHead.next = current; // 连接翻转部分的原尾和后半部分

        return dummy.next;
    }



}
