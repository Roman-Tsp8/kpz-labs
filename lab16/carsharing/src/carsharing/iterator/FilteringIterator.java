package carsharing.iterator;

import java.util.function.Predicate;

/** Базовий ітератор-фільтр: загортає будь-який CarIterator і пропускає авто, що не підходять. */
public abstract class FilteringIterator implements CarIterator {
    private final CarIterator source;
    private final Predicate<Car> filter;
    private Car nextCar;

    protected FilteringIterator(CarIterator source, Predicate<Car> filter) {
        this.source = source;
        this.filter = filter;
        advance();
    }

    private void advance() {
        nextCar = null;
        while (nextCar == null && source.hasNext()) {
            Car candidate = source.next();
            if (filter.test(candidate)) {
                nextCar = candidate;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return nextCar != null;
    }

    @Override
    public Car next() {
        Car result = nextCar;
        advance();
        return result;
    }
}
