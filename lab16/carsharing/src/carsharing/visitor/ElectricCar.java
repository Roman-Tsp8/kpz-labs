package carsharing.visitor;

public class ElectricCar extends AbstractVehicle {
    private final double batteryKwh;

    public ElectricCar(String id, String model, int mileageKm, int monthlyKm, double batteryKwh) {
        super(id, model, mileageKm, monthlyKm);
        this.batteryKwh = batteryKwh;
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
        return "Електромобіль: " + base() + ", батарея " + batteryKwh + " кВт·год";
    }
}
