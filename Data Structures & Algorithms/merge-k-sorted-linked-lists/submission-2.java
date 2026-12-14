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
        if(lists == null || lists.length == 0) return null;
       return mergeList(lists, 0, lists.length - 1);
    }

    public ListNode mergeList(ListNode[] list, int start, int end){
        if(start == end){
            return list[start];
        }
        int mid = start + (end - start) / 2;
        ListNode left = mergeList(list, start, mid);
        ListNode right = mergeList(list, mid + 1, end);
        return merge(left, right);
    }

    public ListNode merge(ListNode first,ListNode second){
        ListNode dummyNode = new ListNode(-1);
        ListNode temp=dummyNode;
        while(first!=null && second!=null){
            if(first.val<=second.val){
                temp.next=first;
                temp=first;
                first=first.next;
            }
            else{
                temp.next=second;
                temp=second;
                second=second.next;
            }
        }
        if(first!=null) temp.next=first;
        else temp.next=second;

        return dummyNode.next;
    }
}