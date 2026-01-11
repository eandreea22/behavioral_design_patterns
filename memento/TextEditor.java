
package memento;

public final class TextEditor {
    private StringBuilder sb = new StringBuilder();
    public void type(String s) { sb.append(s); }
    public String getText() { return sb.toString(); }
    public Memento save() { return new Memento(sb.toString()); }
    public void restore(Memento m) { sb = new StringBuilder(m.state()); }
}
