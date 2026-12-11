import java.util.ArrayList;
import java.util.List;

public abstract class Machine {
    private final String id;
    private final Sensor sensor;
    private final List<Double> readings = new ArrayList<>();

    protected Machine(String id, Sensor sensor) {
        this.id = id;
        this.sensor = sensor;
    }

    public String id() { return id; }

    public void record(double value) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException("bad reading");
        readings.add(value);
    }

    /** True when the latest reading is above the sensor limit. */
    public boolean needsMaintenance() {
        return !readings.isEmpty() && sensor.isOver(readings.get(readings.size() - 1));
    }

    public abstract String advice();
}
