
package visitor;

public final class EvalVisitor implements Visitor<Integer> {
    @Override public Integer visitNum(Num n) { return n.value(); }
    @Override public Integer visitAdd(Add a) { return a.left().accept(this) + a.right().accept(this); }
    @Override public Integer visitMul(Mul m) { return a(m.left()) * a(m.right()); }
    private int a(Expr e) { return e.accept(this); }
}
