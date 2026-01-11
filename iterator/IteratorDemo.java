
package iterator;

public final class IteratorDemo {
    public static void run() {
        System.out.println("[Iterator] Demo");
        NumberRepository repo = new NumberRepository(5);
        for (int n : repo) {
            System.out.print(n + " ");
        }
        System.out.println("");

    }
}
