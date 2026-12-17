
class Solution {
    public ListNode addTwoNumbers(ListNode first, ListNode second) {

        ListNode head = new ListNode(0);
        ListNode temp = head;

        int carryForward = 0;

        while (first != null || second != null || carryForward != 0) {

            int total = carryForward;

            if (first != null) {
                total += first.val;
                first = first.next;
            }

            if (second != null) {
                total += second.val;
                second = second.next;
            }

            int digit = total % 10;
            carryForward = total / 10;

            temp.next = new ListNode(digit);
            temp = temp.next;
        }

        return head.next;
    }
}
