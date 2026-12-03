package carsharing.iterator;

/** Авто в зоні міста (елемент колекції). */
public class Car {
    private final String id;
    private final int chargePercent;
    private final int idleHours;
    private final int routeOrder; // позиція в маршруті обслуговування

    public Car(String id, int chargePercent, int idleHours, int routeOrder) {
        this.id = id;
        this.chargePercent = chargePercent;
        this.idleHours = idleHours;
        this.routeOrder = routeOrder;
    }

    public String getId() {
        return id;
    }

    public int getChargePercent() {
        return chargePercent;
    }

    public int getIdleHours() {
        return idleHours;
    }

    public int getRouteOrder() {
        return routeOrder;
    }

    @Override
    public String toString() {
        return id + " (заряд " + chargePercent + "%, простій " + idleHours + " год, маршрут №" + routeOrder + ")";
    }
}
