public class Worker extends Person{
    protected double hourlyPayRate;

    public Worker(String firstName, String lastName, String ID, String title, int YOB, double hourlyPayRate) {
        super(firstName, lastName, ID, title, YOB);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double calculateWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 40) {
            return hoursWorked * hourlyPayRate;
        } else {
            double overtimeHours = hoursWorked - 40;
            return (40 * hourlyPayRate) + (overtimeHours * hourlyPayRate * 1.5);
        }
    }

    public void displayWeeklyPay(double hoursWorked) {
        double regularPay = Math.min(40, hoursWorked) * hourlyPayRate;
        double overtimeHours = Math.max(0, hoursWorked - 40);
        double overtimePay = overtimeHours * hourlyPayRate * 1.5;

        System.out.printf(
                "%s %s | Regular: %.2f | Overtime: %.2f | Total: %.2f%n",
                firstName, lastName, regularPay, overtimePay, regularPay + overtimePay
        );
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + hourlyPayRate;
    }

    @Override
    public String toXMLDataString() {
        return super.toXMLDataString().replace("</person>",
                "<hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate></person>");
    }

    @Override
    public String toJSONDataString() {
        return super.toJSONDataString().replace("}",
                ", \"hourlyPayRate\": " + hourlyPayRate + " }");
    }
}