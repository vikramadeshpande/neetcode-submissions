class LinkedList {

    private Node head;
    private Node tail;
    private int size;

 public int get(int index) {
        if( head == null || index < 0 || index >= size ) {
            return -1;
        }

        Node temp = head;

        for(int i = 0 ; i < index; i++) {
            temp = temp.next;
        }

        return temp.val;
    }


public void insertHead(int val) {
        Node newHead = new Node(val);

        if( head == null ) {
            head = new Node(val);
            size++;
        } else {
            newHead.next = head;
            head = newHead;
            size++;
        }
    }

    public void insertTail(int val) {

        if( head == null ) {
            head = new Node(val);
            size++;
        } else {

            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }

            Node newTail = new Node(val);
            Node temp1 = temp;
            temp1.next = newTail;
            size++;
        }

    }


    public boolean remove(int index) {

        Node node = head;
        Node n = null;

        if( index < 0 || index >= size ) {
            return false;
        }

        if(index == 0) {
            head = head.next;
            size--;
        } else {
            for (int i = 0; i < index; i++) {
                n = node; // Node before to be deleted node
                node = node.next;
            }

            Node nextNode = n.next.next; // node after to be deleted node
            n.next = nextNode;
            size--;
        }

        return true;
    }
    public ArrayList<Integer> getValues() {
        ArrayList<Integer> list = new ArrayList<>();

        Node temp = head;
        while( temp != null) {
            list.add(temp.val);
            temp = temp.next;
        }

        return list;
    }

    class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

}
