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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq= new PriorityQueue<>(
            (a,b)->a.val -b.val);

        ListNode head = new ListNode(-1);
        ListNode temp = head;

        for(ListNode node : lists){
            if(node !=  null) pq.add(node);
        }
        
        while(!pq.isEmpty()){
            ListNode node = pq.poll();
            temp.next = node;
            temp = node;

            if(temp.next != null) {
                pq.add(temp.next);
            }
        }

        return head.next;        
    }
}