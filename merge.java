public class merge {
    private Node head;
    private Node tail;

    public Node merged(LinkedList first, OtherLinkedList second) {
        if (first.head == null) {
            return second.head;
        }
        if (second.head == null) {
            return first.head;
        }

        Node dummy = new Node(0);
        Node curr = dummy;

        Node L1 = first.head;
        Node L2 = second.head;

        while (L1 != null && L2 != null) {
            curr.next = L1;
            curr = curr.next;
            L1 = L1.next;

            curr.next= L2;
            curr = curr.next;
            L2 = L2.next;
        }

        if (L1 != null) {
            curr.next = L1;
        } else {
            curr.next = L2;
        }
        this.head = dummy.next;  // Optional: update instance variable
        return dummy.next;
    }
}
