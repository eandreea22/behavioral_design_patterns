
package command;

import java.util.ArrayDeque;
import java.util.Deque;

public final class RemoteControl {
    private final Deque<Command> history = new ArrayDeque<>();
    public void submit(Command cmd) { cmd.execute(); history.push(cmd); }
    public void undoLast() { if (!history.isEmpty()) { history.pop().undo(); } }
}
