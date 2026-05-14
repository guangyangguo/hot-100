package lianbiao;

import java.util.HashSet;
import java.util.Set;

public class xiangjiaolianbiao {

    public static void main(String[] args) {

    }

     public class ListNode {
         int val;
         ListNode next;
         ListNode(int x) {
             val = x;
             next = null;
         }
     }





    /*
     * 用"哈希表法"实现
     * 思路：
     * 1. 遍历第一个链表，将所有节点存入哈希表
     * 2. 遍历第二个链表，检查每个节点是否在哈希表中存在
     * 3. 第一个存在的节点就是相交节点
     */
    public ListNode getIntersectionNodeWithHashSet(ListNode headA, ListNode headB) {
        // 创建哈希表存储链表A的所有节点
        Set<ListNode> nodeSet = new HashSet<>();

        // 遍历链表A，将所有节点加入哈希表
        ListNode current = headA;
        while (current != null) {
            nodeSet.add(current);
            current = current.next;
        }

        // 遍历链表B，检查节点是否存在于哈希表中
        current = headB;
        while (current != null) {
            if (nodeSet.contains(current)) {
                // 找到相交节点
                return current;
            }
            current = current.next;
        }

        // 没有找到相交节点
        return null;
    }



     /*
     * 用"长度差法"实现
     * 注意：head比较的是节点引用是否相判断两个链表是否在同一个节点对象上相交
     *      head.val比较的是节点值是否相同，只能判断两个节点存储的值是否相等
     * */
    public ListNode getIntersectionNode1(ListNode headA, ListNode headB) {
        ListNode h1 = headA;
        ListNode h2 = headB;
        int lenA = 1;
        int lenB = 1;
        while (h1.next != null){
            h1 = h1.next;
            lenA++;
        }
        while (h2.next != null){
            h2 = h2.next;
            lenB++;
        }
        if (lenA > lenB){
            int cha = lenA - lenB;
            for (int i = 0; i < cha; i++) {
                headA = headA.next;
            }
        }else {
            int cha = lenB - lenA;
            for (int i = 0; i < cha; i++) {
                headB = headB.next;
            }
        }
        while (headA != headB){
            headA = headA.next;
            headB = headB.next;
        }
        if (headA != null && headB != null){
            return headA;
        }
        return null;
    }
}
