// Last updated: 12/22/2026, 2:38:25 PM

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode l3 = new ListNode(0);
        ListNode dummy = l3;
        int carry = 0;
        int res;

        while (l1 != null || l2 != null) {
            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            res = sum % 10;
            carry = sum / 10;

            l3.next = new ListNode(res);
            l3 = l3.next;
        }

        if (carry != 0) {
            l3.next = new ListNode(carry);
        }

        return dummy.next;
    }
}
