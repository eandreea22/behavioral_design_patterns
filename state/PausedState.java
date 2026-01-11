
package state;

public final class PausedState implements PlayerState {
    @Override public void play(Player p) { System.out.println("Resuming..."); p.setState(new PlayingState()); }
    @Override public void pause(Player p) { System.out.println("Already paused."); }
    @Override public void stop(Player p) { System.out.println("Stopping from pause..."); p.setState(new StoppedState()); }
}
