
import java.io.Serializable;

public class Node1<E> implements Serializable {
    private int key;
    private E data;
    private Node1<E> leftChild;
    private Node1<E> rightChild;

    public Node1(int k, E e) {
        key = k;
        data = e;
        leftChild = null;
        rightChild = null;
    }

    public int getKey() {
        return key;
    }

    public E getData() {
        return data;
    }

    public void setData(E data) {
        this.data = data;
    }

    public Node1<E> getLeftChild() {
        return leftChild;
    }

    public void setLeftChild(Node1<E> leftChild) {
        this.leftChild = leftChild;
    }

    public Node1<E> getRightChild() {
        return rightChild;
    }

    public void setRightChild(Node1<E> rightChild) {
        this.rightChild = rightChild;
    }

    public void display() {
        System.out.print(key + ":");
        System.out.println(data);
    }
}