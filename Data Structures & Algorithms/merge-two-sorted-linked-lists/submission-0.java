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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummyHead=new ListNode();
        
        ListNode temp=dummyHead;
       if(list1==null && list2==null) return null;
     while(list1!=null && list2!=null){
        ListNode newNode=new ListNode();
        if(list1.val<=list2.val){
            newNode.val=list1.val;
            temp.next=newNode;
            temp=newNode;
            list1=list1.next;

        }
        else{
             newNode.val=list2.val;
            temp.next=newNode;
            temp=newNode;
            list2=list2.next;
        }
     }
     while(list1!=null){
        ListNode newNode=new ListNode();
         newNode.val=list1.val;
            temp.next=newNode;
            temp=newNode;
            list1=list1.next;
     }
      while(list2!=null){
        ListNode newNode=new ListNode();
         newNode.val=list2.val;
            temp.next=newNode;
            temp=newNode;
            list2=list2.next;
     }

     return dummyHead.next;
    }
}