import java.util.ArrayList;
import java.util.List;

public class EmployeeController {

    private List<Employee> employees;
    private int nextId;
    private FileManager fileManager;

    public EmployeeController(FileManager fileManager) {
        this.fileManager = fileManager;
        this.employees = fileManager.loadEmployees();
        this.nextId = generateNextId();
    }

    public boolean addEmployee(String name, String department, double salary) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        if (department == null || department.trim().isEmpty()) {
            return false;
        }

        if (salary < 0) {
            return false;
        }

        Employee employee = new Employee(nextId++, name.trim(), department.trim(), salary);
        employees.add(employee);
        saveEmployees();
        return true;
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public Employee findEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public boolean updateEmployee(int id, String name, String department, double salary) {
        Employee employee = findEmployeeById(id);

        if (employee == null) {
            return false;
        }

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        if (department == null || department.trim().isEmpty()) {
            return false;
        }

        if (salary < 0) {
            return false;
        }

        employee.setName(name.trim());
        employee.setDepartment(department.trim());
        employee.setSalary(salary);

        saveEmployees();
        return true;
    }

    public boolean deleteEmployee(int id) {
        Employee employee = findEmployeeById(id);

        if (employee == null) {
            return false;
        }

        employees.remove(employee);
        saveEmployees();
        return true;
    }

    private int generateNextId() {
        int maxId = 0;

        for (Employee employee : employees) {
            if (employee.getId() > maxId) {
                maxId = employee.getId();
            }
        }

        return maxId + 1;
    }

    private void saveEmployees() {
        fileManager.saveEmployees(employees);
    }
}