package carsharing.iterator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Майданчик (парковка) із авто. */
public class Lot {
    private final String name;
    private final List<Car> cars = new ArrayList<>();

    public Lot(String name) {
        this.name = name;
    }

    public Lot add(Car car) {
        cars.add(car);
        return this;
    }

    public String getName() {
        return name;
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
}
