// Recovered your complete brute-force solution. Revisit the O(m+n), O(1) dummy-node merge; your later draft was missing the remaining tail.
import java.util.*;

// ListNode is supplied by LeetCode.
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null && list2 != null) return list2;
        if (list2 == null && list1 != null) return list1;
        if (list1 == null && list2 == null) return null;
        ArrayList<Integer> list = new ArrayList<>();
        ListNode t1 = list1;
        ListNode t2 = list2;
        while (t1 != null) {
            list.add(t1.val);
            t1 = t1.next;
        }
        while (t2 != null) {
            list.add(t2.val);
            t2 = t2.next;
        }
        Collections.sort(list);
        ListNode head = new ListNode(list.get(0));
        ListNode temp = head;
        for (int i = 1; i < list.size(); i++) {
            temp.next = new ListNode(list.get(i));
            temp = temp.next;
        }
        return head;
    }
}
