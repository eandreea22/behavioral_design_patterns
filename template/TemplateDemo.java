
package template;

public final class TemplateDemo {
    public static void run() {
        System.out.println("[Template Method] Demo");
        DataParser csv = new CsvParser();
        DataParser json = new JsonParser();
        csv.parse();
        json.parse();
        System.out.println();
    }
}
