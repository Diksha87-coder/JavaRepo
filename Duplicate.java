
class Solution {
    public ListNode deleteDuplicates(ListNode head) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode prev = dummy;
        ListNode current = head;

        while (current != null && current.next != null) {

            if (current.val == current.next.val) {

                int value = current.val;

                while (current != null && current.val == value) {
                    current = current.next;
                }

                prev.next = current;

            } else {

                prev = current;
                current = current.next;
            }
        }

        return dummy.next;
    }
}
