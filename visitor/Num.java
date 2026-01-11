
package visitor;

public record Num(int value) implements Expr {
    @Override public <T> T accept(Visitor<T> v) { return v.visitNum(this); }
}
