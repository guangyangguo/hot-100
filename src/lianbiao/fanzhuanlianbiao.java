package lianbiao;

public class fanzhuanlianbiao {
    public static void main(String[] args) {
        // 测试头插法
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode reversedHead = reverseList2(head);
        // 打印反转后的链表
        while (reversedHead != null) {
            System.out.print(reversedHead.val + " ");
            reversedHead = reversedHead.next;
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
     * 头插法
     * */
    public static ListNode reverseList2(ListNode head) {
        // 基础情况：空链表或只有一个节点
        if (head == null || head.next == null) {
            return head;
        }
        ListNode newHead = null;
        ListNode current = head;
        while (current != null) {
            // 保存下一个节点
            ListNode next = current.next;
            // 将当前节点插入到新链表头部
            current.next = newHead;
            // 更新新链表头节点
            newHead = current;
            // 移动到原链表下一个节点
            current = next;
        }
        return newHead;
    }

    /*
     * 三指针法实现链表反转，经典，常用，空间复杂度O(1)
     * （https://www.bilibili.com/video/BV1SCtBzyESd/?spm_id_from=333.337.search-card.all.click&vd_source=20369ebb28662dc5fa76099973db92ab）
     * */
    public static ListNode reverseList3(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode prev = null;    // 指向前一个节点
        ListNode current = head; // 指向当前节点
        ListNode next = null;    // 指向下一个节点

        while (current != null) {
            // 保存下一个节点
            next = current.next;
            // 反转当前节点的指针方向
            current.next = prev;
            // 移动指针
            prev = current;
            current = next;
        }

        // prev成为新的头节点
        return prev;
    }

     /*
     * 迭代法（头插法思想）
     * */
    public ListNode reverseList(ListNode head) {
        // 基础情况：空链表或只有一个节点
        if (head == null || head.next == null) {
            return head;
        }

        // 递归反转剩余部分
        ListNode newHead = reverseList(head.next);

        // 反转当前连接
        head.next.next = head;
        head.next = null;

        return newHead;
    }


    /*
    * 递归法
    * */
    public ListNode reverseList1(ListNode head) {
        // 基础情况：空链表或只有一个节点
        if (head == null || head.next == null) {
            return head;
        }

        // 递归反转剩余部分
        ListNode newHead = reverseList1(head.next);

        // 反转当前连接
        head.next.next = head;
        head.next = null;

        return newHead;
    }


}
