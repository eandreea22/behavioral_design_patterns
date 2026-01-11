
package chain;

public final class AuthHandler extends Handler {
    @Override public void handle(Request r) {
        if (!r.authenticated) throw new RuntimeException("Not authenticated");
        System.out.println("Auth OK for user " + r.user);
        super.handle(r);
    }
}
