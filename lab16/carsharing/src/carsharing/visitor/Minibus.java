package carsharing.visitor;

public class Minibus extends AbstractVehicle {
    private final int seats;
    private final double fuelPer100Km;

    public Minibus(String id, String model, int mileageKm, int monthlyKm, int seats, double fuelPer100Km) {
        super(id, model, mileageKm, monthlyKm);
        this.seats = seats;
        this.fuelPer100Km = fuelPer100Km;
    }

    public int getSeats() {
        return seats;
    }

    public double getFuelPer100Km() {
        return fuelPer100Km;
    }

    @Override
    public void accept(FleetVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Мікроавтобус: " + base() + ", місць " + seats;
    }
}
