
package observer;

public final class NewsChannel implements Channel {
    private final String name;
    private String lastNews;
    public NewsChannel(String name) { this.name = name; }
    @Override public void update(String news) { lastNews = news; System.out.println(name + " received: " + news.trim()); }
    public String lastNews() { return lastNews; }
}
