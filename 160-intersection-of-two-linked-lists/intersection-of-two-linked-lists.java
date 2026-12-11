/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode tempA = headA;
        ListNode tempB = headB;
        int sizeA = 0;
        int sizeB = 0;

        while(tempA != null){
            sizeA++;
            tempA = tempA.next;
        }
        while(tempB != null){
            sizeB++;
            tempB = tempB.next;
        }
        tempA = headA;
        tempB = headB;
        int n = Math.abs(sizeB - sizeA);

        if(sizeB > sizeA){
            for(int i =1; i<=n; i++){
                tempB = tempB.next;
            }
        }
        else{
            for(int i =1; i<=n; i++){
                tempA = tempA.next;
            }
        }

        while(tempA != tempB){
            
            tempA = tempA.next;
            tempB  = tempB.next;
        }
        return tempA;
         
         

    }
}