package Stack;

import java.util.Stack;

public class StackTest {
    public static void main(String[] args) {
        // ********************************************************
        // Stack = LIFO, Stores objects in vertical tower pattern
        // ********************************************************

        Stack<String> stack = new Stack<String>();
        System.out.println(stack.empty());

        stack.push("b");
        stack.push("d");
        stack.push("Z");
        stack.push("F");
        stack.push("a");

//        String lastAlpha = stack.pop();
        System.out.println(stack.peek());
        System.out.println(stack.search("Z"));

        System.out.println(stack);
    }
}

// Use cases
// Undo/redo
// moving back/forward
// backtracking algo (maze, file directories)
// calling functions (call stack)