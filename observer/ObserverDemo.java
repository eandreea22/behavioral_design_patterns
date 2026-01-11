
package observer;

public final class ObserverDemo {
    public static void run() {
        System.out.println("[Observer] Demo");
        NewsAgency agency = new NewsAgency();
        Channel ch1 = new NewsChannel("Channel One");
        Channel ch2 = new NewsChannel("Channel Two");
        agency.addObserver(ch1);
        agency.addObserver(ch2);
        agency.setNews("Breaking: Design Patterns demo!");

        System.out.println();
    }
}
