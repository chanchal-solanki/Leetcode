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
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null) return head;
        return mergeSort(head);     
    }

    public ListNode mergeSort(ListNode head){
        if(head == null || head.next == null) return head;

        ListNode mid = findMiddle(head);
        ListNode rightHead = mid.next;
        mid.next = null;

        ListNode left = mergeSort(head);
        ListNode right = mergeSort(rightHead);

        return merge(left,right);
    }

    public ListNode merge(ListNode left , ListNode right){
        ListNode temp = new ListNode(-1);
        ListNode head = temp;

        while(left!= null && right != null){
            if(left.val > right.val){
                temp.next = right;
                right = right.next;
            }else{
                temp.next = left;
                left = left.next;
            }
            temp = temp.next;
        }

        if(left != null) temp.next = left;
        if(right != null) temp.next = right;
        return head.next;
    }

    public ListNode findMiddle(ListNode head){
        if(head == null || head.next == null) return head;  

        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;   
    }
}