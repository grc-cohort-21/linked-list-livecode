public class MyLL<T>{
  private class Node<E> {
    public E value;
    public Node<E> next;
    public Node<E> prev;
    
  public Node(E value, Node<E> next) {
    this.value = value;
    this.next = next;
    this.prev = null;
  } 
}
  private Node<T> head;
  private Node<T> tail;

  public MyLL() {
    head = null;
  }

  public void printList() {
    Node<T> current = head;

    while (current != null) {
        System.out.println(current.value);
        current = current.next;
      }
    }

    public void makeDoubly() {
      Node<T> current = head;
      Node<T> previous = null;

      while (current != null) {
        current.prev = previous;
        previous = current;
        current = current.next;
      }
      tail = previous;
    }

    public void findTail() {
      Node<T> current = head;
      
      while (current.next != null) {
        current = current.next;
      }
      tail = current;
      System.out.println(tail.value);
    }

    public void printListBackward() {
      makeDoubly();
      Node<T> current = tail;
      while (current != null) {
        System.out.println(current.value);
        current = current.prev;
      }
    }
    
    public void addToBack(T toAdd) {
      Node<T> newNode = new Node<>(toAdd, null);
      if (head == null) {
        head = newNode;
        tail = newNode;
        return;
      }
      Node<T> current = head;

      while (current.next != null) {
        current = current.next;
      }
      current.next = newNode;
      //newNode.prev = current;
      //tail = newNode;
    }

    public boolean contains(T toFind) {
      Node<T> current = head;
      while (current != null) {
        if (current.value.equals(toFind)) {
            return true;
        }
        current = current.next;
      }
      return false;
   }

    // remove the first node that has toRemove
    public T remove(T toRemove) {
      if (head == null) {
        return null;
      }
      
      if (head.value == toRemove) {
        head = head.next;
      }

      Node<T> current = head;

      while (current.next != null) {
        if (current.next.value.equals(toRemove)) {
            current.next = current.next.next;
            return toRemove;
          }
          current = current.next;
       }

      return null;
  }
}

