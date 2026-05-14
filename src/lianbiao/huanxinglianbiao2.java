package lianbiao;

public class huanxinglianbiao2 {

    public static void main(String[] args) {
        System.out.println(11);
    }



    class ListNode {
        int val;
        ListNode next;
        ListNode(int x) {
            val = x;
            next = null;
        }
    }


    /*
    * 首先进行是否为环形链表的判断，如果是，将其中一个指针回到头节点，再同时移动两个指针(都一步一步走)，直到相遇，则返回相遇的节点
    * */
    public static ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast){
                slow = head;
                while (slow != fast){
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }
}
