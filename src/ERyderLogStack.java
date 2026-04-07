import java.util.Stack;

public class ERyderLogStack {
    private Stack<ERyderLog> stack = new Stack<>();

    public void push(ERyderLog log) {
        stack.push(log);
    }

    public void viewSystemLogs() {
        for (ERyderLog log : stack) {
            System.out.println(log);
        }
    }
}
