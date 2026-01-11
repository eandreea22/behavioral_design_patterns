
package command;

public final class CommandDemo {
    public static void run() {
        System.out.println("[Command] Demo");
        Light livingRoomLight = new Light("Living Room");
        Command on = new TurnOnCommand(livingRoomLight);
        Command off = new TurnOffCommand(livingRoomLight);

        RemoteControl remote = new RemoteControl();
        remote.submit(on);
        remote.submit(off);
        remote.undoLast();
        System.out.println();
    }
}
