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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next=head;
        ListNode grprev=dummy;

        while(true){
            ListNode kth = grprev;
            for(int i=0;i<k&&kth!=null;i++){
                kth=kth.next;
            }if(kth==null)break;
            ListNode grpnext =kth.next;
            ListNode prev=grpnext;
            ListNode cur=grprev.next;
            while(cur !=grpnext){
                ListNode nex=cur.next;
                cur.next=prev;
                prev=cur;
                cur=nex;
            }
            ListNode temp = grprev.next;
            grprev.next=kth;
            grprev=temp;
        }
        return dummy.next;
    }
}