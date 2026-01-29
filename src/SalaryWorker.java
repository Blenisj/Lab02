public class SalaryWorker extends Worker{

    private double annualSalary;

    public SalaryWorker(String firstName, String lastName, String ID, String title,
                        int YOB, double annualSalary) {
        super(firstName, lastName, ID, title, YOB, 0);
        this.annualSalary = annualSalary;
    }

    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        return annualSalary / 52;
    }

    @Override
    public void displayWeeklyPay(double hoursWorked) {
        System.out.printf(
                "%s %s | Salary Worker | Weekly Pay: %.2f (Annual: %.2f)%n",
                firstName, lastName, calculateWeeklyPay(hoursWorked), annualSalary
        );
    }

    @Override
    public String toCSV() {
        return super.toCSV() + "," + annualSalary;
    }

    @Override
    public String toXMLDataString() {
        return super.toXMLDataString().replace("</person>",
                "<annualSalary>" + annualSalary + "</annualSalary></person>");
    }

    @Override
    public String toJSONDataString() {
        return super.toJSONDataString().replace("}",
                ", \"annualSalary\": " + annualSalary + " }");
    }
}