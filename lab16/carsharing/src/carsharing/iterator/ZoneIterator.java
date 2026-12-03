package carsharing.iterator;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * ConcreteIterator: обхід усіх авто зони разом із вкладеними зонами (в глибину, без рекурсії).
 * Має власний стан (стек), тому кілька ітераторів однієї зони працюють незалежно.
 */
public class ZoneIterator implements CarIterator {
    private final Deque<Object> stack = new ArrayDeque<>();
    private Car nextCar;

    public ZoneIterator(Zone root) {
        stack.push(root);
        advance();
    }

    private void advance() {
        nextCar = null;
        while (!stack.isEmpty() && nextCar == null) {
            Object top = stack.pop();
            if (top instanceof Car) {
                nextCar = (Car) top;
            } else if (top instanceof Lot) {
                pushReversed(((Lot) top).getCars());
            } else {
                Zone zone = (Zone) top;
                pushReversed(zone.getSubZones()); // піде другим
                pushReversed(zone.getLots());     // спершу майданчики самої зони
            }
        }
    }

    private void pushReversed(List<?> items) {
        for (int i = items.size() - 1; i >= 0; i--) {
            stack.push(items.get(i));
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
