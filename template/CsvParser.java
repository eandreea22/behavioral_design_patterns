
package template;

public final class CsvParser extends DataParser {
    @Override protected void read() { System.out.println("Reading CSV..."); }
    @Override protected void transform() { System.out.println("Transforming CSV rows..."); }
}
