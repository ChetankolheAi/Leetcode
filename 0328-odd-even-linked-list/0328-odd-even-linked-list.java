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
    public ListNode oddEvenList(ListNode head) {
        if(head==null)return null;
        if(head.next ==  null || head.next.next == null) return head;
        ListNode oddHead = null;
        ListNode oddTemp = null;
        ListNode evenHead = null;
        ListNode evenTemp = null;

        ListNode temp = head;
        int count = 0;
        while(temp!=null){
            count++;
            if(count%2==1)
            {
                if(oddHead == null)
                {
                    oddHead = temp;
                    oddTemp = oddHead;
                }
                else
                {
                    oddTemp.next = temp;
                    oddTemp = oddTemp.next;
                }
            }
            else if(count%2==0)
            {
                if(evenHead == null)
                {
                    evenHead = temp;
                    evenTemp = evenHead;
                }
                else
                {
                    evenTemp.next = temp;
                    evenTemp = evenTemp.next;
                }
            }
            temp = temp.next;
        }
        oddTemp.next = null;
        evenTemp.next = null;

        ListNode temp2 = oddHead;
        while(temp2.next!=null)
        {
            System.out.println(temp2.val);
            temp2 = temp2.next;
        }
        temp2.next = evenHead;
        

        return oddHead;
        
    }
}