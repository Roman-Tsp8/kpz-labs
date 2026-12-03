package carsharing.iterator;

/** ConcreteIterator для аналітики: авто, що простоюють понад задану кількість годин. */
public class IdleCarIterator extends FilteringIterator {
    public IdleCarIterator(CarAggregate aggregate, int minIdleHours) {
        super(aggregate.iterator(), car -> car.getIdleHours() > minIdleHours);
    }
}
