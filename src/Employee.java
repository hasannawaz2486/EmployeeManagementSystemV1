public class Employee {

    private int id;
    private String name;
    private String department;
    private double salary;

    //default created
    public Employee() {

    }

    //parametrized constructor
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    //making getter setter to implement Encapsulation
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String toFileFormat() {
        return id + "," + name + "," + department + "," + salary;
    }


    //taking object from file
    public static Employee fromFileFormat(String line) {
        String[] parts = line.split(",", 4);

        int id = Integer.parseInt(parts[0]);
        String name = parts[1];
        String department = parts[2];
        double salary = Double.parseDouble(parts[3]);

        return new Employee(id, name, department, salary);
    }

    //to string

    @Override
    public String toString() {
        return "ID: " + id +
                " | Name: " + name +
                " | Department: " + department +
                " | Salary: " + salary;
    }
}