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
        if(head==null||head.next==null){
            return head;
        }
        ListNode mid=findMid(head);
        ListNode t=mid.next;
        mid.next=null;
        ListNode x=merge(sortList(head),sortList(t));
        return x;                                   
        
        
    } 
    public static ListNode findMid(ListNode head){
        ListNode s=head;
        ListNode f=head;
        while(f.next!=null&&f.next.next!=null){
            s=s.next;
            f=f.next.next;
        }
       
        return s;
    }
    public static ListNode merge(ListNode l1,ListNode l2){
        ListNode d=new ListNode(-1);
        ListNode p1=l1;
        ListNode p2=l2;
        ListNode p=d;
        while(p1!=null&&p2!=null){
            if(p1.val<=p2.val){
                p.next=p1;
                p1=p1.next;
            }else{
                p.next=p2;
                p2=p2.next;
            }
            p=p.next;
        }
        if(p1!=null){
            p.next=p1;
        }
        if(p2!=null){
            p.next=p2;
        }
        return d.next;
    }
}