
package visitor;

public interface Visitor<T> {
    T visitNum(Num n);
    T visitAdd(Add a);
    T visitMul(Mul m);
}
