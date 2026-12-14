package singlyLinkedList;

import java.sql.SQLOutput;

public class Main {
    public static void main (String[] args){
        singlyLinkedList<Integer> slist=new singlyLinkedList<Integer>();
        slist.addFirst(10 );
        slist.addFirst(20 );
        slist.addFirst(30 );
        slist.addFirst(90);
        slist.addFirst(80 );
        slist.removeFirst();
        System.out.println(slist.getFirst());
        slist.removeFirst();
        System.out.println(slist.getList());
        slist.display();
    }
}

