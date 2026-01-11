
package state;

public final class PlayingState implements PlayerState {
    @Override public void play(Player p) { System.out.println("Already playing."); }
    @Override public void pause(Player p) { System.out.println("Pausing..."); p.setState(new PausedState()); }
    @Override public void stop(Player p) { System.out.println("Stopping..."); p.setState(new StoppedState()); }
}
