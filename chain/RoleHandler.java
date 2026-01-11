
package chain;

public final class RoleHandler extends Handler {
    private final String requiredRole;
    public RoleHandler(String role) { this.requiredRole = role; }
    @Override public void handle(Request r) {
        if (!requiredRole.equals(r.role)) throw new RuntimeException("Forbidden: requires role " + requiredRole);
        System.out.println("Role OK: " + r.role);
        super.handle(r);
    }
}
