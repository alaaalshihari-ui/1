package singlyLinkedList;

import org.w3c.dom.Node;

import java.security.spec.RSAOtherPrimeInfo;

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
public E removeFirst(){
    if (isEmpty())return null;
    E delete =head.getElement();
    head=head.getNext();
    size--;
    if (isEmpty())
        tail=head;
    return delete;
}
public void addList(E element){
    Node<E> newNode=new Node(element,null);
    if (isEmpty())
        head=newNode;
    //tail = head ;

    else
        tail.setNext(newNode);
    //tail=newNode;
    tail=newNode;
    size++;
}
public  E removeLast() {
    if (isEmpty()) return null;
    E delete = tail.getElement();
    if (head == tail) {
        head = null;
        tail = head;
    } else {
        Node<E> temp = head;
        while (temp.getNext() != tail) {
            temp = temp.getNext();
        }
        temp.setNext(null);
        tail = temp;
    }
    size--;
    return tail.getElement();
}
public void display(){
    Node<E> temp = head;
    while (temp!=null){
        System.out.println(temp.getElement()+"-->");
        temp=temp.getNext();

    }
    System.out.println("null");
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
