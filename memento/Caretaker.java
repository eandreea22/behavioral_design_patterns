
package memento;

import java.util.ArrayDeque;
import java.util.Deque;

public final class Caretaker {
    private final Deque<Memento> stack = new ArrayDeque<>();
    public void save(Memento m) { stack.push(m); }
    public Memento undo() { return stack.pop(); }
}
