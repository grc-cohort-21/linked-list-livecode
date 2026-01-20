public class MyLL<T> {
    private class Node<E> {
        public E value;
        public Node<E> next;
        public Node<E> previous;
  
        public Node(Node<E> previous, E value, Node<E> next) {
            this.previous = previous;
            this.value = value;
            this.next = next;
        }
    }

    private Node<T> head;
    private Node<T> tail;

    public MyLL() {
        head = null;
        tail = null;
    }

    public void addToBack(T toAdd) {
        Node<T> newNode = new Node<>(null, toAdd, null);
        if(head == null) { 
            newNode.next = this.head;
            this.head = newNode;
            tail = newNode;
            return;
        }

        Node<T> current = tail;
        current.next = new Node<>(current, toAdd, null);
        tail = current.next;
    }

    public void printList() {
        Node<T> current = head;

        while(current != null) {
            System.out.println(current.value);
            current = current.next;
        }
    }

    public void printBack() {
        Node<T> current = tail;

        while(current != null) {
            System.out.println(current.value);
            current = current.previous;
        }
    }

    public boolean contains(T toFind) {
        Node<T> current = head;

        while(current != null) {
            if(current.value.equals(toFind)) { return true; }
            current = current.next;
        }
        return false;
    }

    //remove the first node that has toRemove
    public T remove(T toRemove) {
        if(head == null) { return null; }
        if(head.value.equals(toRemove)) { 
            head = head.next;
            head.previous = null;
            return toRemove;
        }
        
        Node<T> current = head;
        Node<T> behind = head;
      
        while(current != null && !current.value.equals(toRemove))
        {
            behind = current;
            current = current.next;
        }
      
        if (current == null) { return null; }
        else 
        { 
            behind.next = current.next;
            return toRemove;
        }
    }
}