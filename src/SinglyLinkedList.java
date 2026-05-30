
import java.io.Serializable;

public class SinglyLinkedList<E> implements Serializable {
    private Node<E> head = null;
    private Node<E> tail = null;
    private int size = 0;

    public SinglyLinkedList() { }

   
    public Node<E> getHead() {
        return head;
    }

    public Node<E> getTail() {
        return tail;
    }

    public int getSize() {
        return size;
    }

   
    public void setHead(Node<E> head) {
        this.head = head;
        if (head == null) {
            this.tail = null;
            this.size = 0;
        }
    }

    public void setTail(Node<E> tail) {
        this.tail = tail;
        if (tail == null && this.head == null) {
            this.size = 0;
        }
    }

    
    public int size() { 
        return size; 
    }

    public boolean isEmpty() { 
        return size == 0; 
    }

    public E first() {
        if (isEmpty()) return null;
        return head.getData();
    }

    public E last() {
        if (isEmpty()) return null;
        return tail.getData();  // Fixed bug: was returning head.getData()
    }

    public void addFirst(E e) {
        head = new Node<>(e, head);
        if (size == 0)
            tail = head;
        size++;
    }

    public void addLast(E e) {
        Node<E> newest = new Node<>(e, null);
        if (isEmpty())
            head = newest;
        else
            tail.setNext(newest);
        tail = newest;
        size++;
    }

    public E removeFirst() {
        if (isEmpty()) return null;
        E answer = head.getData();
        head = head.getNext();
        size--;
        if (size == 0)
            tail = null;
        return answer;
    }

    public E removeLast() {
        if (isEmpty()) return null;
        E answer = tail.getData();
        if (head == tail) {
            head = tail = null;
        } else {
            Node<E> tmp = head;
            while (tmp.getNext() != tail)
                tmp = tmp.getNext();
            tmp.setNext(null);
            tail = tmp;
        }
        size--;
        return answer;
    }

    public void display() {
        for (Node<E> tmp = head; tmp != null; tmp = tmp.getNext())
            System.out.println(tmp.getData());
    }
}