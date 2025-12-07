public class OtherLinkedList {
     Node head;

    public OtherLinkedList() {
        this.head = null;
    }
    public void add(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
        }
        else{
            Node end = head;
            while(end.next != null){
                end = end.next;
            }
            end.next = newNode;
        }
    }

    public void reverse(){
        Node previous = null;
        Node current = head;
        while(current != null) {
            Node after = current.next;
            current.next = previous;
            previous = current;
            current = after;
        }
        head = previous;
    }
    public void display(){
        Node current = head;
        while(current != null){
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.print("null");
    }

}
