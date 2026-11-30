class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int size = 0;
        ListNode temp = head;

        while(temp != null){
            size++;
            temp = temp.next;
        }

        int index = size - n;

        if(index == 0){
            return head.next;
        }

        temp = head;
        int i = 1;

        while(i < index){
            temp = temp.next;
            i++;
        }

        temp.next = temp.next.next;

        return head;
    }
}