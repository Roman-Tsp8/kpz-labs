package carsharing.memento;

import carsharing.util.Log;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Caretaker: профіль клієнта. Зберігає знімки, але не може ні прочитати, ні змінити їх вміст.
 */
public class ClientProfile {
    private final String clientName;
    private final Map<String, Car.Memento> saved = new LinkedHashMap<>();

    public ClientProfile(String clientName) {
        this.clientName = clientName;
    }

    public void save(String name, Car car) {
        saved.put(name, car.save());
        Log.log("ClientProfile", "збережено «" + name + "» для клієнта " + clientName
                + " з авто " + car.getPlate() + " [" + car.getModel() + "]");
    }

    public void restore(String name, Car car) {
        Car.Memento m = saved.get(name);
        if (m == null) {
            Log.log("ClientProfile", "немає збереженого налаштування «" + name + "»");
            return;
        }
        try {
            car.restore(m);
            Log.log("ClientProfile", "відновлено «" + name + "» в авто " + car.getPlate());
        } catch (IllegalArgumentException e) {
            Log.log("ClientProfile", "ВІДХИЛЕНО: " + e.getMessage());
        }
    }
}
