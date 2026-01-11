
package iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class NumberRepository implements Iterable<Integer> {
    private final int size;
    public NumberRepository(int size) { this.size = size; }
    @Override public Iterator<Integer> iterator() { return new It(); }
    private final class It implements Iterator<Integer> {
        private int cur = 0;
        @Override public boolean hasNext() { return cur < size; }
        @Override public Integer next() { if (!hasNext()) throw new NoSuchElementException(); return cur++; }
    }
}
