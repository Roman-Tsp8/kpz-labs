package carsharing;

import carsharing.iterator.CarAggregate;
import carsharing.iterator.CarIterator;
import carsharing.iterator.IdleCarIterator;
import carsharing.iterator.Lot;
import carsharing.iterator.LowChargeRouteIterator;
import carsharing.iterator.Zone;
import carsharing.memento.ClientProfile;
import carsharing.util.Log;
import carsharing.visitor.Co2Visitor;
import carsharing.visitor.ElectricCar;
import carsharing.visitor.Fleet;
import carsharing.visitor.HybridCar;
import carsharing.visitor.InsuranceVisitor;
import carsharing.visitor.MaintenanceVisitor;
import carsharing.visitor.Minibus;
import carsharing.visitor.PetrolCar;
import carsharing.visitor.Vehicle;

/** Раннер: окремий метод для кожної ситуації варіанта 8 «Каршерінг "Міськавто"». */
public class Main {

    public static void main(String[] args) {
        task1Visitor();
        task2Memento();
        task3Iterator();
    }

    // ---------- Завдання 1: Visitor — операції над парком ----------
    static void task1Visitor() {
        Log.section("Завдання 1 (Visitor): операції над парком");
        Fleet fleet = new Fleet();
        fleet.add(new PetrolCar("CE1001AA", "Skoda Octavia", 48_300, 2400, 1.6, 7.2));
        fleet.add(new HybridCar("CE1002AA", "Toyota Corolla Hybrid", 31_200, 2100, 4.5, 1.3));
        fleet.add(new ElectricCar("CE1003AA", "Nissan Leaf", 19_900, 1800, 40.0));
        fleet.add(new Minibus("CE1004AA", "Ford Transit", 76_500, 3500, 9, 9.8));

        stateOfFleet("ДО", fleet);

        Log.log("Main", "--- операція 1: страхування ---");
        fleet.accept(new InsuranceVisitor());

        Log.log("Main", "--- операція 2: планування ТО ---");
        fleet.accept(new MaintenanceVisitor());

        Log.log("Main", "--- нова операція 3: викиди CO2 (додано одним класом Co2Visitor) ---");
        fleet.accept(new Co2Visitor());

        stateOfFleet("ПІСЛЯ", fleet);
    }

    private static void stateOfFleet(String when, Fleet fleet) {
        Log.log("Fleet", "стан парку " + when + " операцій (" + fleet.getVehicles().size() + " авто):");
        for (Vehicle v : fleet.getVehicles()) {
            System.out.println("            " + v);
        }
    }

    // ---------- Завдання 2: Memento — налаштування авто для клієнта ----------
    static void task2Memento() {
        Log.section("Завдання 2 (Memento): налаштування авто клієнта");
        carsharing.memento.Car car1 = new carsharing.memento.Car("CE1234AA", "Renault Zoe");
        ClientProfile profile = new ClientProfile("Іваненко О.");

        Log.log("Main", "авто ДО налаштування: " + car1);
        car1.configureSeat(7);
        car1.configureMirrors(12);
        car1.configureClimate(22.5, "AUTO");
        car1.configureMedia(45, "BLUETOOTH");
        Log.log("Main", "клієнт налаштував авто: " + car1);
        profile.save("мій профіль", car1);

        car1.configureSeat(3);
        car1.configureClimate(27.0, "COOL");
        car1.configureMedia(80, "RADIO");
        Log.log("Main", "налаштування змінено під час поїздки: " + car1);

        profile.restore("мій профіль", car1);
        Log.log("Main", "після відновлення в тому ж авто: " + car1);

        carsharing.memento.Car car2 = new carsharing.memento.Car("CE5678BB", "Renault Zoe");
        Log.log("Main", "ІНШЕ авто тієї ж моделі ДО відновлення: " + car2);
        profile.restore("мій профіль", car2);
        Log.log("Main", "ІНШЕ авто ПІСЛЯ відновлення: " + car2);

        carsharing.memento.Car car3 = new carsharing.memento.Car("CE9999CC", "Nissan Leaf");
        Log.log("Main", "авто іншої моделі: " + car3);
        profile.restore("мій профіль", car3);
        Log.log("Main", "авто іншої моделі після спроби (без змін): " + car3);
    }

    // ---------- Завдання 3: Iterator — обхід авто для обслуговування ----------
    static void task3Iterator() {
        Log.section("Завдання 3 (Iterator): обхід авто для обслуговування");
        Zone city = buildCity();
        Zone center = city.getSubZones().get(0);

        Log.log("Main", "ДО обходів: у місті " + city.countCars() + " авто, у зоні «Центр» "
                + center.countCars());

        Log.log("Main", "--- служба обслуговування: заряд < 20%, у порядку маршруту ---");
        print("Service", new LowChargeRouteIterator(city, 20));

        Log.log("Main", "--- диспетчер: усі авто зони «Центр», включно з вкладеними ---");
        print("Dispatcher", center.iterator());

        Log.log("Main", "--- аналітика (простій > 24 год) і диспетчер ЗАРАЗ ОДНОЧАСНО ---");
        CarIterator analytics = new IdleCarIterator(city, 24);
        CarIterator dispatcher = center.iterator();
        while (analytics.hasNext() || dispatcher.hasNext()) {
            if (analytics.hasNext()) {
                Log.log("Analytics", String.valueOf(analytics.next()));
            }
            if (dispatcher.hasNext()) {
                Log.log("Dispatcher", String.valueOf(dispatcher.next()));
            }
        }

        Log.log("Main", "ПІСЛЯ обходів колекція не змінилась: у місті " + city.countCars()
                + " авто, у зоні «Центр» " + center.countCars());
    }

    private static void print(String source, CarIterator it) {
        int count = 0;
        while (it.hasNext()) {
            Log.log(source, String.valueOf(it.next()));
            count++;
        }
        Log.log(source, "обхід завершено, авто: " + count);
    }

    private static Zone buildCity() {
        Zone oldTown = new Zone("Старе місто")
                .addLot(new Lot("Ратуша")
                        .add(new carsharing.iterator.Car("CE3001AA", 9, 30, 2))
                        .add(new carsharing.iterator.Car("CE3002AA", 64, 2, 9)));
        Zone square = new Zone("Площа (вкладена в Старе місто)")
                .addLot(new Lot("Фонтан")
                        .add(new carsharing.iterator.Car("CE3101AA", 15, 50, 1)));
        oldTown.addSubZone(square);

        Zone center = new Zone("Центр")
                .addLot(new Lot("Театральна")
                        .add(new carsharing.iterator.Car("CE2001AA", 18, 5, 4))
                        .add(new carsharing.iterator.Car("CE2002AA", 82, 26, 10)))
                .addLot(new Lot("Центральний ринок")
                        .add(new carsharing.iterator.Car("CE2003AA", 47, 1, 11)))
                .addSubZone(oldTown);

        Zone suburb = new Zone("Передмістя")
                .addLot(new Lot("Торговий центр")
                        .add(new carsharing.iterator.Car("CE4001AA", 11, 72, 3))
                        .add(new carsharing.iterator.Car("CE4002AA", 95, 8, 12)));

        return new Zone("Місто").addSubZone(center).addSubZone(suburb);
    }
}
