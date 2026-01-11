
package mediator;

public final class User {
    private final String name;
    private final Mediator mediator;
    public User(String name, Mediator mediator) { this.name = name; this.mediator = mediator; mediator.register(this); }
    public void send(String msg) { mediator.relay(name, msg); }
}
