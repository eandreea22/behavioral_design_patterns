
package chain;

public abstract class Handler {
    private Handler next;
    public Handler linkWith(Handler next) { this.next = next; return next; }
    public void handle(Request r) { if (next != null) next.handle(r); }
}
