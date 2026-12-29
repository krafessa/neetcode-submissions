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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) return list2;
        if (list2 == null) return list1;
        final ListNode merged = new ListNode(Math.min(list1.val, list2.val), new ListNode());
        if (list1.val <= list2.val) list1 = list1.next;
        else list2 = list2.next;
        ListNode current = merged.next;
        while (list1 != null || list2 != null) {
            Integer val1 = Optional.ofNullable(list1).map(l -> l.val).orElse(Integer.MAX_VALUE);
            Integer val2 = Optional.ofNullable(list2).map(l -> l.val).orElse(Integer.MAX_VALUE);
            current.val = Math.min(val1, val2);
            if (val1 <= val2) list1 = list1.next;
            else list2 = list2.next;
            if (list1 != null || list2 != null) {
                current.next = new ListNode();
                current = current.next;
            }
        }
        return merged;
    }
}