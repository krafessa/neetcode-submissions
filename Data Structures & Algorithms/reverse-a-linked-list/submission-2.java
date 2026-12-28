/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {
        if (head == null) return null;
        final Deque<Integer> lifo = new ArrayDeque<>();
        while (head.next != null) {
            lifo.addFirst(head.val);
            head = head.next;
        }
        lifo.addFirst(head.val);
        ListNode reversed = new ListNode(lifo.removeFirst(), new ListNode());
        if (lifo.isEmpty()) {
            reversed.next = null;
            return reversed;
        }
        ListNode current = reversed.next;
        while (!lifo.isEmpty()) {
            current.val = lifo.removeFirst();
            if (!lifo.isEmpty()) {
                current.next = new ListNode();
                current = current.next;
            }
        }
        return reversed;
    }
}
