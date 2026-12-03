package carsharing.visitor;

public class PetrolCar extends AbstractVehicle {
    private final double engineVolumeL;
    private final double fuelPer100Km;

    public PetrolCar(String id, String model, int mileageKm, int monthlyKm,
                     double engineVolumeL, double fuelPer100Km) {
        super(id, model, mileageKm, monthlyKm);
        this.engineVolumeL = engineVolumeL;
        this.fuelPer100Km = fuelPer100Km;
    }

    public double getEngineVolumeL() {
        return engineVolumeL;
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
        return "Бензинове: " + base() + ", двигун " + engineVolumeL + " л";
    }
}
