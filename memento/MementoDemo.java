
package memento;

public final class MementoDemo {
    public static void run() {
        System.out.println("[Memento] Demo");
        TextEditor editor = new TextEditor();
        Caretaker history = new Caretaker();
        editor.type("Hello ");
        history.save(editor.save());
        editor.type("World!");
        System.out.println("Current: " + editor.getText());
        editor.restore(history.undo());
        System.out.println("After undo: " + editor.getText());
        System.out.println();
    }
}
