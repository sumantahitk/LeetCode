class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {

        if(head == null) return null;

        ListNode temp = head, prev = null;
        int c = 0;

        while(temp != null) {
            c++;
            temp = temp.next;
        }

        if(n == c) return head.next;

        c = c - n;
        temp = head;

        while(c > 0) {
            prev = temp;
            temp = temp.next;
            c--;
        }

        prev.next = temp.next;

        return head;
    }
}