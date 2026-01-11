
package observer;

import java.util.ArrayList;
import java.util.List;

public final class NewsAgency {
    private final List<Channel> channels = new ArrayList<>();
    private String news;
    public void addObserver(Channel c) { channels.add(c); }
    public void removeObserver(Channel c) { channels.remove(c); }
    public void setNews(String news) {
        this.news = news;
        for (Channel c : channels) c.update(news);
    }
    public String getNews() { return news; }
}
