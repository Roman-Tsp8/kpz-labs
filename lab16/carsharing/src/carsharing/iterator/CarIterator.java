package carsharing.iterator;

/** Iterator: єдиний інтерфейс обходу, не залежить від внутрішньої структури зон. */
public interface CarIterator {
    boolean hasNext();

    Car next();
}
