package carsharing.visitor;

/** Visitor: окремий метод visit для кожного конкретного типу авто. */
public interface FleetVisitor {
    String name();

    void visit(PetrolCar car);

    void visit(HybridCar car);

    void visit(ElectricCar car);

    void visit(Minibus car);

    /** Викликається після обходу всього парку (підсумок операції). */
    default void onComplete() {
    }
}
