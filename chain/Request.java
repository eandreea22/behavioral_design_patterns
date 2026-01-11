
package chain;

public final class Request {
    public final String user;
    public final String role;
    public final int requestCount;
    public final String payload;
    public final boolean authenticated;
    public Request(String user, String role, int requestCount, String payload, boolean authenticated) {
        this.user = user; this.role = role; this.requestCount = requestCount; this.payload = payload; this.authenticated = authenticated;
    }
}
