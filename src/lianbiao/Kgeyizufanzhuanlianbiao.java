package lianbiao;

public class Kgeyizufanzhuanlianbiao {

    public static void main(String[] args) {
        ListNode head = new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5)))));
        ListNode listNode = reverseKGroup(head, 2);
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

    public static ListNode reverseKGroup(ListNode head, int k) {
        ListNode node = head;
        int len = 0;
        while (node != null){
            len++;
            node = node.next;
        }
        int groups = len / k;
        int start = 1;
        while (groups-- > 0){
            head = reverseFromPosition(head, start, k);
            start += k;
        }
        return head;
    }


    /*
    * 核心逻辑：
    * 1. 检查链表是否为空或k小于等于1，直接返回头节点。
    * 2. 创建哑节点dummy，将其next指向头节点，简化头节点的处理。
    * 3. 找到起始位置的前一个节点prevStart，从dummy开始遍历，遍历start-1次。
    * 4. 如果prevStart的next为空，说明起始位置超出链表长度，返回头节点。
    * 5. 从prevStart的next开始，翻转count个节点。
    * 6. 翻转完成后，将prevStart的next指向翻转后的新头节点，将原头节点的next指向当前节点current。
    * 7. 返回哑节点的next，即新的头节点。
    * */
    public static ListNode reverseFromPosition(ListNode head, int start, int count) {
        if (head == null || count <= 1 || start < 1) {
            return  head;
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
