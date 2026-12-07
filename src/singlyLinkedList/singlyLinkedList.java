package singlyLinkedList;

public class singlyLinkedList <E> {
private Node<E> head=null;
private Node<E> tail=null;
private int size=0;

public int size(){
    return size;
}
public boolean isEmpty(){
    return size()==0;
}
public void addFirst(E element){
Node<E> newNode=new Node(element,head) ;
head=newNode;
if (isEmpty())
    tail=head;
size++;
}
public E getFirst(){
    return head.getElement();

}
    public E getList(){
        return tail.getElement();}

class Node <E>{
    private E element;
    private Node<E> next;

    public Node(E element, Node<E> next) {
        this.element = element;
        this.next = next;
    }

    public E getElement() {
        return element;
    }

    public void setElement(E element) {
        this.element = element;
    }

    public Node<E> getNext() {
        return next;
    }

    public void setNext(Node<E> next) {
        this.next = next;
    }
}



}
