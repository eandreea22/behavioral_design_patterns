
package visitor;

public final class VisitorDemo {
    public static void run() {
        System.out.println("[Visitor] Demo");
        Expr expr = new Add(new Num(2), new Mul(new Num(3), new Num(4)));
        EvalVisitor eval = new EvalVisitor();
        PrintVisitor print = new PrintVisitor();
        System.out.println("Expr: " + expr.accept(print));
        System.out.println("Value: " + expr.accept(eval));
        System.out.println();
    }
}
