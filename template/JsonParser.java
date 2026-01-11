
package template;

public final class JsonParser extends DataParser {
    @Override protected void read() { System.out.println("Reading JSON..."); }
    @Override protected void transform() { System.out.println("Transforming JSON structure..."); }
    @Override protected void output() { System.out.println("Writing JSON results..."); }
}
