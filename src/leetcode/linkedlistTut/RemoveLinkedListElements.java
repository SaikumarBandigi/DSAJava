package leetcode.linkedlistTut;

class ListNode {
    int data;
    ListNode next;

    public ListNode(int data) {
        this.data = data;
    }
}

public class RemoveLinkedListElements {

    ListNode head;

    // Insert at the end
    void insert(int num) {
        ListNode obj = new ListNode(num);
        if (head == null) {
            head = obj;
            return;
        }
        ListNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = obj;
    }

    // Print linked list
    void printList() {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;   // Move to next node
        }

        System.out.println("-> null");
    }

    public static void main(String[] args) {

        RemoveLinkedListElements obj = new RemoveLinkedListElements();

        // Create:
        // 1 -> 6 -> 2 -> 6 -> 3 -> null
        obj.insert(6);

        System.out.println("Before removing:");
        obj.printList();

        // Remove all nodes having value 6
        obj.head = obj.removeElements(obj.head, 6);

        System.out.println("After removing:");
        obj.printList();
    }

    public ListNode removeElements(ListNode head, int val) {

        ListNode dummy = new ListNode(0);

        dummy.next = head;

        ListNode temp = dummy;

        while (temp.next != null) {
            if (temp.next.data == val) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
        }
        return dummy.next;
    }

}