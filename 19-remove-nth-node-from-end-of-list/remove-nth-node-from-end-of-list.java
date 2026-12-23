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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null){
            return null;
        }
        if(head.next==null){
            if(n==1){
                return null;
            }else{
                return head;
            }
        }
        /*if(n<=0){
            return head;
        }*/
        int cnt=0;
        ListNode t=head;
        while(t!=null){
            cnt++;
            t=t.next;
        }
        
        /*if(n>cnt){
            return head;
        }*/
        int ind=cnt-n;
        if(ind==0){
            return head.next;
        }
        cnt=0;
        t=head;
        while(cnt!=ind-1){
            cnt++;
            t=t.next;

        }
        t.next=t.next.next;
        return head;
        
    }
}