import java.util.Collections;
import java.util.LinkedList;

public class MergeTwoLists {

    public static void main(String[] args ) {
        ListNode l1 = new ListNode(1);
        l1.next = new ListNode(2);
        l1.next.next = new ListNode(4);

        // Build second list: 1 -> 3 -> 4
        ListNode l2 = new ListNode(1);
        l2.next = new ListNode(3);
        l2.next.next = new ListNode(4);

        System.out.println("List 1:");
        printList(l1);
        System.out.println("List 2:");
        printList(l2);

        // Merge and print
        ListNode merged = solution(l1, l2);
        System.out.println("Merged list:");
        printList(merged);
    }
    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {

            System.out.print(current.val);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;

        }

        System.out.println();
    }

    public static class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) {
           this.val = val;
       }
       ListNode(int val, ListNode next) {
           this.val = val; this.next = next;
       }
  }

    public static ListNode solution(ListNode list1, ListNode list2) {
        LinkedList<Integer> values = new LinkedList<>();
        while(list1 != null) {
            values.add(list1.val);
            list1 = list1.next;
        }
        while(list2 != null) {
            values.add(list2.val);
            list2 = list2.next;
        }
        Collections.sort(values);
        ListNode l3 = new ListNode(0);
        ListNode cur = l3;
        for (int val : values) {
            cur.next = new ListNode(val);
            cur = cur.next;
        }
        return l3.next;
    }

    public static ListNode IterativeSolution(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                tail.next = list1;
                list1 = list1.next;
            }
            else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }

        if (list1 != null)  {
            tail.next = list1;
        }
        if (list2 != null) {
            tail.next = list2;
        }

        return dummy.next;
    }
}


/*
Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]
Example 2:

Input: list1 = [], list2 = []
Output: []
Example 3:

Input: list1 = [], list2 = [0]
Output: [0]
 */