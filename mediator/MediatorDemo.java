
package mediator;

public final class MediatorDemo {
    public static void run() {
        System.out.println("[Mediator] Demo");
        ChatRoom chat = new ChatRoom();
        User alice = new User("Alice", chat);
        User bob = new User("Bob", chat);
        alice.send("Hello Bob!");
        bob.send("Hi Alice!");
        System.out.println();
    }
}
