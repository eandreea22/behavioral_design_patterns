
package state;

public final class StoppedState implements PlayerState {
    @Override public void play(Player p) { System.out.println("Starting playback..."); p.setState(new PlayingState()); }
    @Override public void pause(Player p) { System.out.println("Cannot pause. Player stopped."); }
    @Override public void stop(Player p) { System.out.println("Already stopped."); }
}
