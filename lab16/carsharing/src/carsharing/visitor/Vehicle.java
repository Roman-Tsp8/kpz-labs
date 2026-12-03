package carsharing.visitor;

/** Element: авто парку, що приймає відвідувача. */
public interface Vehicle {
    String getId();

    String getModel();

    int getMileageKm();

    int getMonthlyKm();

    void accept(FleetVisitor visitor);
}
