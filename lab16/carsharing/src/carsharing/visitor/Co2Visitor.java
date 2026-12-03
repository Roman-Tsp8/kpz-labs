package carsharing.visitor;

import carsharing.util.Log;

/**
 * Операція 3 (додається ПІЗНІШЕ): викиди CO2 за рік (кг) для звіту міській раді.
 * Один новий клас; жоден клас авто не змінюється.
 */
public class Co2Visitor implements FleetVisitor {
    private static final double PETROL_KG_PER_L = 2.31;
    private static final double DIESEL_KG_PER_L = 2.68;
    private double total;

    @Override
    public String name() {
        return "Co2Visitor";
    }

    @Override
    public void visit(PetrolCar car) {
        add(car, fuelCo2(car, car.getFuelPer100Km(), PETROL_KG_PER_L, 1.0), "бензин");
    }

    @Override
    public void visit(HybridCar car) {
        // гібрид ~40% пробігу їде на електротязі
        add(car, fuelCo2(car, car.getFuelPer100Km(), PETROL_KG_PER_L, 0.6), "бензин, 60% пробігу на ДВЗ");
    }

    @Override
    public void visit(ElectricCar car) {
        add(car, 0.0, "електротяга, викидів на виході немає");
    }

    @Override
    public void visit(Minibus car) {
        add(car, fuelCo2(car, car.getFuelPer100Km(), DIESEL_KG_PER_L, 1.0), "дизель");
    }

    private double fuelCo2(Vehicle car, double per100, double kgPerL, double share) {
        double yearKm = car.getMonthlyKm() * 12.0;
        return yearKm / 100.0 * per100 * kgPerL * share;
    }

    private void add(Vehicle car, double kg, String basis) {
        total += kg;
        Log.log(name(), car.getId() + " (" + car.getClass().getSimpleName() + "): "
                + Log.num(kg) + " кг CO2/рік — " + basis);
    }

    @Override
    public void onComplete() {
        Log.log(name(), "ПІДСУМОК для звіту міській раді: " + Log.num(total) + " кг CO2/рік");
    }
}
