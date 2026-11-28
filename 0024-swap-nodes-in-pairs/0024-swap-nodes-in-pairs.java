class Solution {
    public ListNode swapPairs(ListNode head) {
        if(head == null || head.next == null) return head;

        ListNode s = head;
        ListNode e = head.next.next;

        ListNode newNode = reverse(s, e);
        s.next = swapPairs(e);

        return newNode;
    }

    public ListNode reverse(ListNode s, ListNode e) {
        ListNode cur = s;
        ListNode prev = null;

        while(cur != e) {
            ListNode fwd = cur.next;
            cur.next = prev;
            prev = cur;
            cur = fwd;
        }

        return prev;
    }
}