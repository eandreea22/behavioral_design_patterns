
package visitor;

public final class PrintVisitor implements Visitor<String> {
    @Override public String visitNum(Num n) { return Integer.toString(n.value()); }
    @Override public String visitAdd(Add a) { return "(" + a.left().accept(this) + " + " + a.right().accept(this) + ")"; }
    @Override public String visitMul(Mul m) { return "(" + m.left().accept(this) + " * " + m.right().accept(this) + ")"; }
}
