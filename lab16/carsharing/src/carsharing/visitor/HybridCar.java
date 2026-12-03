package carsharing.visitor;

public class HybridCar extends AbstractVehicle {
    private final double fuelPer100Km;
    private final double batteryKwh;

    public HybridCar(String id, String model, int mileageKm, int monthlyKm,
                     double fuelPer100Km, double batteryKwh) {
        super(id, model, mileageKm, monthlyKm);
        this.fuelPer100Km = fuelPer100Km;
        this.batteryKwh = batteryKwh;
    }

    public double getFuelPer100Km() {
        return fuelPer100Km;
    }

    public double getBatteryKwh() {
        return batteryKwh;
    }

    @Override
    public void accept(FleetVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Гібрид: " + base() + ", батарея " + batteryKwh + " кВт·год";
    }
}
