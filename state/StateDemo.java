
package state;

public final class StateDemo {
    public static void run() {
        System.out.println("[State] Demo");
        Player player = new Player();
        player.play();
        player.pause();
        player.stop();
        System.out.println();
    }
}
