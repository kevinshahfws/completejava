package LinkedLists;

import java.util.LinkedList;

public class LinkedListsTest {
    public static void main(String[] args) {
        LinkedList<String> linked = new LinkedList<String>();
        linked.offer("A");
        linked.offer("B");
        linked.offer("C");
        linked.offer("D");
        linked.offer("F");

        linked.add(4, "E");

        System.out.println(linked);

    }
}
