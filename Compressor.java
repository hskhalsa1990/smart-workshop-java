public class Compressor extends Machine {
    public Compressor(String id) { super(id, new Sensor("temperature C", 95)); }
    @Override public String advice() { return "Check oil level and clean the cooler"; }
}
