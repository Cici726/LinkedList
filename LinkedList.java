public class LinkedList {
     Node head;

    public LinkedList() {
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
            System.out.print(current.data);
            if (current.next != null){
                System.out.print( " -> ");
            }
            current = current.next;
        }
    }

    public void deleteAndSkip(int data, int number){
        Node curr = head;
        while(curr.next != null){
            while(curr.next.data != data){
                curr = curr.next;
            }
            for(int i = 0; i <= number-1; i++){
                curr.next = curr.next.next;
            }
            return;
        }
    }

}
