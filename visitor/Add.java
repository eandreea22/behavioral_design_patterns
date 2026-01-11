
package visitor;

public record Add(Expr left, Expr right) implements Expr {
    @Override public <T> T accept(Visitor<T> v) { return v.visitAdd(this); }
}
