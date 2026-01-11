
package interpreter;

public final class InterpreterDemo {
    public static void run() {
        System.out.println("[Interpreter] Demo");

        Context ctx = new Context();
        Expression expr = new RpnExpression("2 3 4 * + 5 -");
        int val = expr.interpret(ctx);
        System.out.println("RPN: 2 3 4 * + 5 - => " + val + "");

    }
}
