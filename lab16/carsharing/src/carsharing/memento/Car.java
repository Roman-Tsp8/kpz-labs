package carsharing.memento;

/**
 * Originator: авто з закритим станом налаштувань.
 * Поля приватні; зберегти/відновити їх можна лише через вкладений {@link Memento}.
 */
public class Car {
    private final String plate;
    private final String model;

    // закритий стан систем авто
    private int seatPosition;      // 1..10
    private int mirrorAngle;       // градуси
    private double climateTemp;    // °C
    private String climateMode;    // AUTO / COOL / HEAT
    private int mediaVolume;       // 0..100
    private String mediaSource;    // RADIO / BLUETOOTH / USB

    public Car(String plate, String model) {
        this.plate = plate;
        this.model = model;
        this.seatPosition = 5;
        this.mirrorAngle = 0;
        this.climateTemp = 21.0;
        this.climateMode = "AUTO";
        this.mediaVolume = 30;
        this.mediaSource = "RADIO";
    }

    public String getPlate() {
        return plate;
    }

    public String getModel() {
        return model;
    }

    public void configureSeat(int position) {
        this.seatPosition = position;
    }

    public void configureMirrors(int angle) {
        this.mirrorAngle = angle;
    }

    public void configureClimate(double temp, String mode) {
        this.climateTemp = temp;
        this.climateMode = mode;
    }

    public void configureMedia(int volume, String source) {
        this.mediaVolume = volume;
        this.mediaSource = source;
    }

    /** Створює знімок стану. */
    public Memento save() {
        return new Memento(model, seatPosition, mirrorAngle, climateTemp, climateMode, mediaVolume, mediaSource);
    }

    /** Відновлює стан зі знімка; дозволено лише для тієї ж моделі. */
    public void restore(Memento m) {
        if (!model.equals(m.model)) {
            throw new IllegalArgumentException("Знімок для моделі «" + m.model
                    + "» не можна відновити в авто моделі «" + model + "»");
        }
        this.seatPosition = m.seatPosition;
        this.mirrorAngle = m.mirrorAngle;
        this.climateTemp = m.climateTemp;
        this.climateMode = m.climateMode;
        this.mediaVolume = m.mediaVolume;
        this.mediaSource = m.mediaSource;
    }

    @Override
    public String toString() {
        return plate + " [" + model + "]: сидіння=" + seatPosition + ", дзеркала=" + mirrorAngle
                + "°, клімат=" + climateTemp + "°C/" + climateMode
                + ", мультимедіа=" + mediaVolume + "%/" + mediaSource;
    }

    /**
     * Memento: незмінний знімок. Поля й конструктор приватні — бачить лише Car.
     * Зовнішні класи (профіль) отримують лише модель.
     */
    public static final class Memento {
        private final String model;
        private final int seatPosition;
        private final int mirrorAngle;
        private final double climateTemp;
        private final String climateMode;
        private final int mediaVolume;
        private final String mediaSource;

        private Memento(String model, int seatPosition, int mirrorAngle, double climateTemp,
                        String climateMode, int mediaVolume, String mediaSource) {
            this.model = model;
            this.seatPosition = seatPosition;
            this.mirrorAngle = mirrorAngle;
            this.climateTemp = climateTemp;
            this.climateMode = climateMode;
            this.mediaVolume = mediaVolume;
            this.mediaSource = mediaSource;
        }

        public String getModel() {
            return model;
        }
    }
}
