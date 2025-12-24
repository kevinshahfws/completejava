package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueueTest {
    public static void main(String[] args) {
        // ********************************************************
        // Queue = FIFO, Designed to hold element prior to processing, Linear data structure
        // ********************************************************

        Queue<String> queue = new LinkedList<>();
        queue.offer("Karen");
        queue.offer("Chad");
        queue.offer("Steve");
        queue.offer("Harold");

        System.out.println(queue.peek());
        queue.poll();
        queue.poll();
        queue.poll();
        System.out.println(queue.peek());
        System.out.println(queue.isEmpty());
        System.out.println(queue.size());
        System.out.println(queue.contains("Harold"));
    }
}

// Use cases
// Keyboard buffer
// Printer queue
// LinkedList, PriorityQueue, Breadth-First Search