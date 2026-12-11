public class Lathe extends Machine {
    public Lathe(String id) { super(id, new Sensor("vibration mm/s", 7.1)); }
    @Override public String advice() { return "Check spindle bearings and chuck balance"; }
}
