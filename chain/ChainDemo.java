
package chain;

public final class ChainDemo {
    public static void run() {
        System.out.println("[Chain of Responsibility] Demo");
        Handler chain = new AuthHandler().linkWith(new RoleHandler("ADMIN")).linkWith(new PayloadValidationHandler());
        Request r = new Request("alice", "ADMIN", 1, "{data}", true);
        chain.handle(r);
        System.out.println("Request processed.");

    }
}
