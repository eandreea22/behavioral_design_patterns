
package interpreter;

import java.util.ArrayDeque;
import java.util.Deque;

public final class RpnExpression implements Expression {
    private final String expr;
    public RpnExpression(String expr) { this.expr = expr; }
    @Override public int interpret(Context ctx) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (String tok : expr.split("\s+")) {
            switch (tok) {
                case "+" -> stack.push(stack.pop() + stack.pop());
                case "-" -> { int b = stack.pop(); int a = stack.pop(); stack.push(a - b); }
                case "*" -> stack.push(stack.pop() * stack.pop());
                default -> stack.push(Integer.parseInt(tok));
            }
        }
        return stack.pop();
    }
}
