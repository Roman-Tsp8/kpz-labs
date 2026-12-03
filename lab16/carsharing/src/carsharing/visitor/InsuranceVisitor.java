package carsharing.visitor;

import carsharing.util.Log;

/** Операція 1: річна вартість страхування (грн). */
public class InsuranceVisitor implements FleetVisitor {
    private double total;

    @Override
    public String name() {
        return "InsuranceVisitor";
    }

    @Override
    public void visit(PetrolCar car) {
        double cost = 12000 + car.getEngineVolumeL() * 2500;
        add(car, cost, "12000 + двигун " + car.getEngineVolumeL() + " л × 2500");
    }

    @Override
    public void visit(HybridCar car) {
        double cost = 14000 + car.getBatteryKwh() * 100;
        add(car, cost, "14000 + батарея " + car.getBatteryKwh() + " кВт·год × 100");
    }

    @Override
    public void visit(ElectricCar car) {
        double cost = 11000 + car.getBatteryKwh() * 40;
        add(car, cost, "11000 + батарея " + car.getBatteryKwh() + " кВт·год × 40");
    }

    @Override
    public void visit(Minibus car) {
        double cost = 20000 + car.getSeats() * 800;
        add(car, cost, "20000 + " + car.getSeats() + " місць × 800");
    }

    private void add(Vehicle car, double cost, String formula) {
        total += cost;
        Log.log(name(), car.getId() + " (" + car.getClass().getSimpleName() + "): " + formula
                + " = " + Log.num(cost) + " грн/рік");
    }

    @Override
    public void onComplete() {
        Log.log(name(), "ПІДСУМОК страхування парку: " + Log.num(total) + " грн/рік");
    }
}
