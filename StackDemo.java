import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("Undo");
        stack.push("Redo");
        System.out.println("Popped: " + stack.pop());
        System.out.println("Remaining top: " + stack.peek());
    }
}
