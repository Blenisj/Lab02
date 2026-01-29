import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Worker> workers = new ArrayList<>();

        workers.add(new Worker("Jake", "Blenis", "W001", "Mr.", 2003, 22.25));
        workers.add(new Worker("Ashley", "King", "W002", "Ms.", 2004, 18.0));
        workers.add(new Worker("Mike", "Brown", "W003", "Mr.", 1995, 18.75));

        workers.add(new SalaryWorker("James", "Kirk", "S001", "Dr.", 2000, 78000));
        workers.add(new SalaryWorker("Luke", "Skywalker", "S002", "Prof.", 1975, 92000));
        workers.add(new SalaryWorker("Carol", "Baskins", "S003", "Ms.", 1983, 85000));

        double[] weeks = {40, 50, 40};

        for (int i = 0; i < weeks.length; i++) {
            System.out.println("\n===== WEEK " + (i + 1) + " (" + weeks[i] + " hrs) =====");
            for (Worker w : workers) {
                w.displayWeeklyPay(weeks[i]);
            }
        }
    }
}
