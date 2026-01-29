import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SalaryWorkerTest {

    @Test
    void testWeeklySalaryCalculation() {
        SalaryWorker sw = new SalaryWorker(
                "Alice", "White", "S001", "Dr.", 1980, 52000
        );

        assertEquals(1000.0, sw.calculateWeeklyPay(40), 0.01);
        assertEquals(1000.0, sw.calculateWeeklyPay(50), 0.01);
    }

    @Test
    void testSalaryWorkerIsWorker() {
        SalaryWorker sw = new SalaryWorker(
                "Bob", "Green", "S002", "Prof.", 1975, 78000
        );
        assertTrue(sw instanceof Worker);
    }

    @Test
    void testSalaryWorkerIsPerson() {
        SalaryWorker sw = new SalaryWorker(
                "Carol", "Black", "S003", "Ms.", 1983, 85000
        );
        assertTrue(sw instanceof Person);
    }

    @Test
    void testToCSVIncludesAnnualSalary() {
        SalaryWorker sw = new SalaryWorker(
                "Dan", "Gray", "S004", "Mr.", 1990, 91000
        );
        assertTrue(sw.toCSV().contains("91000"));
    }
}
