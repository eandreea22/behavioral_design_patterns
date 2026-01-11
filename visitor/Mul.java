
package visitor;

public record Mul(Expr left, Expr right) implements Expr {
    @Override public <T> T accept(Visitor<T> v) { return v.visitMul(this); }
}
