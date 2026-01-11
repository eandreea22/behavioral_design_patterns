
package strategy;

import java.util.Arrays;

public final class StrategyDemo {
    public static void run() {
        System.out.println("[Strategy] Demo");
        int[] data = {5, 1, 4, 2, 3};
        SortContext ctx = new SortContext(new BubbleSortStrategy());
        System.out.println("Bubble sort: " + Arrays.toString(ctx.sort(data.clone())));
        ctx.setStrategy(new JavaBuiltInSortStrategy());
        System.out.println("Built-in sort: " + Arrays.toString(ctx.sort(data.clone())));
        System.out.println();
    }
}
