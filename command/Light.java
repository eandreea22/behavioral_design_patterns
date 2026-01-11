
package command;

public final class Light {
    private final String name;
    private boolean on;
    public Light(String name) { this.name = name; }
    public void turnOn() { on = true; System.out.println(name + " light ON"); }
    public void turnOff() { on = false; System.out.println(name + " light OFF"); }
    public boolean isOn() { return on; }
}
