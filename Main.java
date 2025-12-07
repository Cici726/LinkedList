public class Main {
    public static void main(String[] args) {
        LinkedList first = new LinkedList();
        OtherLinkedList second = new OtherLinkedList();
        merge merger = new merge();

        first.add(1);
        first.add(2);
        first.add(3);
        first.add(4);
        first.add(5);
        first.deleteAndSkip(2,2);
        first.display();
       System.out.println();

        second.add(1);
        second.add(2);
        second.add(3);
        second.display();
        System.out.println();

        Node mergerHead = merger.merged(first, second);

        Node curr = mergerHead;
        while(curr!= null){
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");

    
    }
}