package carsharing.iterator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Зона міста: має власні майданчики й вкладені зони (довільна глибина). */
public class Zone implements CarAggregate {
    private final String name;
    private final List<Lot> lots = new ArrayList<>();
    private final List<Zone> subZones = new ArrayList<>();

    public Zone(String name) {
        this.name = name;
    }

    public Zone addLot(Lot lot) {
        lots.add(lot);
        return this;
    }

    public Zone addSubZone(Zone zone) {
        subZones.add(zone);
        return this;
    }

    public String getName() {
        return name;
    }

    public List<Lot> getLots() {
        return Collections.unmodifiableList(lots);
    }

    public List<Zone> getSubZones() {
        return Collections.unmodifiableList(subZones);
    }

    public int countCars() {
        CarIterator it = iterator();
        int n = 0;
        while (it.hasNext()) {
            it.next();
            n++;
        }
        return n;
    }

    @Override
    public CarIterator iterator() {
        return new ZoneIterator(this);
    }
}
