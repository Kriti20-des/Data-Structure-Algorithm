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
    public int pairSum(ListNode head) {
        
        ListNode slow = head;
        ListNode fast = head;
        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode second = reverse(slow);
        ListNode first = head;
        int maxSum = 0;

        while(second != null){
            int sum = first.val + second.val ;
            maxSum = Math.max(maxSum, sum);
            first = first.next;
            second = second.next;
        }
        return maxSum;
    }

    public ListNode reverse(ListNode head){
        ListNode prev = null ;
        ListNode curr = head ;
        while(curr != null){
            ListNode nextNode = curr.next;
            curr.next = prev ;
            prev = curr;
            curr = nextNode;
        }
        return prev;
    }
}