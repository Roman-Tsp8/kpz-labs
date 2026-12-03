package carsharing.visitor;

/** Спільні дані всіх авто. Жодної бізнес-операції (страхування, ТО, CO2) тут немає. */
public abstract class AbstractVehicle implements Vehicle {
    private final String id;
    private final String model;
    private final int mileageKm;
    private final int monthlyKm;

    protected AbstractVehicle(String id, String model, int mileageKm, int monthlyKm) {
        this.id = id;
        this.model = model;
        this.mileageKm = mileageKm;
        this.monthlyKm = monthlyKm;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public int getMileageKm() {
        return mileageKm;
    }

    @Override
    public int getMonthlyKm() {
        return monthlyKm;
    }

    protected String base() {
        return id + " " + model + ", пробіг " + mileageKm + " км";
    }
}
