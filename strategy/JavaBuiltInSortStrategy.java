
package strategy;

import java.util.Arrays;

public final class JavaBuiltInSortStrategy implements SortStrategy {
    @Override public int[] sort(int[] a) { Arrays.sort(a); return a; }
}
