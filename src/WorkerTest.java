import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WorkerTest {

    @Test
    void testRegularPay() {
        Worker w = new Worker("John", "Doe", "W001", "Mr.", 1990, 20.0);
        assertEquals(800.0, w.calculateWeeklyPay(40), 0.01);
    }

    @Test
    void testOvertimePay() {
        Worker w = new Worker("Jane", "Smith", "W002", "Ms.", 1988, 20.0);
        // 40 * 20 + 10 * (20 * 1.5) = 800 + 300 = 1100
        assertEquals(1100.0, w.calculateWeeklyPay(50), 0.01);
    }

    @Test
    void testUnder40Hours() {
        Worker w = new Worker("Mike", "Brown", "W003", "Mr.", 1995, 18.0);
        assertEquals(540.0, w.calculateWeeklyPay(30), 0.01);
    }

    @Test
    void testWorkerIsPerson() {
        Worker w = new Worker("Sam", "Green", "W004", "Mr.", 1992, 22.0);
        assertTrue(w instanceof Person);
    }

    @Test
    void testToCSVIncludesHourlyRate() {
        Worker w = new Worker("Anna", "Blue", "W005", "Ms.", 1991, 25.0);
        assertTrue(w.toCSV().contains("25.0"));
    }
}
