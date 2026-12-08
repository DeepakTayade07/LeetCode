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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null){
            return head;
        }

        ListNode curr = head;
        int size = 0;

        while(curr!=null){
            curr = curr.next;
            size++;
        }

        int newK = k%size;
        ListNode tail = head;
        if(newK==0){
            return head;
        }
        for(int i=0; i<size-newK-1; i++){
            tail = tail.next;
        }
        ListNode newHead = tail.next;

        ListNode last = head;
        while(last.next != null){
            last = last.next;
        }

        last.next = head;
        tail.next = null;

        return newHead;

    }
}