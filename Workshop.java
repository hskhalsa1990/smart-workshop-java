import java.util.ArrayList;
import java.util.List;

public class Workshop {
    private final List<Machine> machines = new ArrayList<>();

    public void add(Machine m) { machines.add(m); }

    public List<String> alerts() {
        return machines.stream()
                .filter(Machine::needsMaintenance)
                .map(m -> m.id() + ": " + m.advice())
                .toList();
    }

    public static void main(String[] args) {
        Workshop w = new Workshop();
        Machine lathe = new Lathe("L-01");
        Machine air = new Compressor("C-01");
        w.add(lathe);
        w.add(air);
        lathe.record(8.4);
        air.record(72);
        w.alerts().forEach(System.out::println);
    }
}
