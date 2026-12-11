/** A reading source attached to a machine. */
public record Sensor(String name, double limit) {
    public boolean isOver(double value) { return value > limit; }
}
