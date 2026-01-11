
package mediator;

import java.util.ArrayList;
import java.util.List;

public final class ChatRoom implements Mediator {
    private final List<User> users = new ArrayList<>();
    @Override public void register(User u) { users.add(u); }
    @Override public void relay(String from, String msg) {
        for (User u : users) {
            System.out.println("[" + from + "] -> (broadcast): " + msg);
        }
    }
}
