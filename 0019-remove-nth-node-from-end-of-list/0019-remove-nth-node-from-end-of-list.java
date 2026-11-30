class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        head = reverse(head);
        ListNode temp = head;

        if(n == 1){
            head = head.next;
            return reverse(head);
        }

        int i = 1;
        while(i < n - 1){
            temp = temp.next;
            i++;
        }

        temp.next = temp.next.next;

        return reverse(head);
    }

    public ListNode reverse(ListNode head){
        if(head == null) return null;

        ListNode cur = head;
        ListNode fwd = head.next;
        ListNode prev = null;

        while(cur != null){
            cur.next = prev;
            prev = cur;
            cur = fwd;
            if(fwd != null) fwd = fwd.next;
        }

        return prev;
    }
}