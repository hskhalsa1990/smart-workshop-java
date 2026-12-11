import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class WorkshopTest {
    @Test void noReadingMeansNoAlert() {
        assertFalse(new Lathe("L").needsMaintenance());
    }
    @Test void limitItselfIsSafe() {
        Machine c = new Compressor("C");
        c.record(95);
        assertFalse(c.needsMaintenance());
    }
    @Test void overLimitRaisesAlert() {
        Workshop w = new Workshop();
        Machine l = new Lathe("L-01");
        w.add(l);
        l.record(9);
        assertEquals(List.of("L-01: Check spindle bearings and chuck balance"), w.alerts());
    }
    @Test void rejectsNaN() {
        assertThrows(IllegalArgumentException.class, () -> new Lathe("L").record(Double.NaN));
    }
}
