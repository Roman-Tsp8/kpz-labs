package carsharing.visitor;

import carsharing.util.Log;

/** Операція 2: планування технічного обслуговування за пробігом. */
public class MaintenanceVisitor implements FleetVisitor {
    private int planned;

    @Override
    public String name() {
        return "MaintenanceVisitor";
    }

    @Override
    public void visit(PetrolCar car) {
        plan(car, 10_000, "заміна масла та фільтрів");
    }

    @Override
    public void visit(HybridCar car) {
        plan(car, 12_000, "огляд ДВЗ + діагностика гібридної системи");
    }

    @Override
    public void visit(ElectricCar car) {
        plan(car, 20_000, "діагностика батареї та гальм (без масла)");
    }

    @Override
    public void visit(Minibus car) {
        plan(car, 8_000, "масло, гальма, огляд ходової (пасажирський)");
    }

    private void plan(Vehicle car, int intervalKm, String works) {
        int left = intervalKm - car.getMileageKm() % intervalKm;
        int days = Math.max(1, left * 30 / Math.max(1, car.getMonthlyKm()));
        planned++;
        Log.log(name(), car.getId() + ": інтервал " + intervalKm + " км, до ТО " + left
                + " км (≈ " + days + " дн.) — " + works);
    }

    @Override
    public void onComplete() {
        Log.log(name(), "ПІДСУМОК: заплановано ТО для " + planned + " авто");
    }
}
