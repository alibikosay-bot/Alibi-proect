package library;

public class Librarian {
    private String name;
    private int employeeId;
    private double salary;

    public Librarian() {
        this.name = "Staff";
        this.employeeId = 0;
        this.salary = 0.0;
    }

    public Librarian(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        setSalary(salary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            this.salary = 0.0;
        }
    }

    public double calculateAnnualSalary() {
        return salary * 12;
    }

    public void giveRaise(double amount) {
        if (amount > 0) {
            this.salary += amount;
            System.out.println(name + "'s new salary is: " + this.salary + " KZT");
        } else {
            System.out.println("Raise amount must be positive.");
        }
    }
}