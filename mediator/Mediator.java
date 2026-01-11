
package mediator;

public interface Mediator {
    void register(User u);
    void relay(String from, String msg);
}
