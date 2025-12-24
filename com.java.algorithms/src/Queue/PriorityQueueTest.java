package Queue;

import java.util.Collections;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueTest {
    public static void main(String[] args) {
        // ********************************************************
        // PriorityQueue = FIFO, serves higher priority element first and then lower priority
        // ********************************************************

        Queue<String> gpa = new PriorityQueue<>(Collections.reverseOrder());
        gpa.offer("B");
        gpa.offer("C");
        gpa.offer("A");
        gpa.offer("F");
        gpa.offer("D");

        while (!gpa.isEmpty()) {
            System.out.println(gpa.poll());
        }
    }
}

// Use cases
// Undo/redo
// moving back/forward
// backtracking algo (maze, file directories)
// calling functions (call stack)