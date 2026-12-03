package carsharing.iterator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * ConcreteIterator для служби обслуговування: авто з низьким зарядом у порядку маршруту.
 * Порядок маршруту не збігається з порядком зберігання, тому ітератор бере підходящі авто
 * з базового обходу колекції й впорядковує їх за routeOrder (власний список — власний курсор).
 */
public class LowChargeRouteIterator implements CarIterator {
    private final List<Car> route = new ArrayList<>();
    private int cursor;

    public LowChargeRouteIterator(CarAggregate aggregate, int maxChargePercent) {
        CarIterator source = aggregate.iterator();
        while (source.hasNext()) {
            Car car = source.next();
            if (car.getChargePercent() < maxChargePercent) {
                route.add(car);
            }
        }
        route.sort(Comparator.comparingInt(Car::getRouteOrder));
    }

    @Override
    public boolean hasNext() {
        return cursor < route.size();
    }

    @Override
    public Car next() {
        return route.get(cursor++);
    }
}
