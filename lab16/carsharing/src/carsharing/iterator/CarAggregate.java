package carsharing.iterator;

/** Aggregate: колекція, що створює ітератор (обхід «в глибину» за замовчуванням). */
public interface CarAggregate {
    CarIterator iterator();
}
