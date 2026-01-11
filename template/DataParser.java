
package template;

public abstract class DataParser {
    public final void parse() { read(); transform(); output(); }
    protected abstract void read();
    protected abstract void transform();
    protected void output() { System.out.println("Output complete."); }
}
