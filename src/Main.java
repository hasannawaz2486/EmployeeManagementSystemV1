import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager("employees.txt");
        EmployeeController controller = new EmployeeController(fileManager);

        while (true) {
            showMenu();
            int choice = readInt(scanner, AppMessages.ENTER_CHOICE);

            switch (choice) {
                case 1:
                    addEmployee(scanner, controller);
                    break;

                case 2:
                    showAllEmployees(controller);
                    break;

                case 3:
                    searchEmployeeById(scanner, controller);
                    break;

                case 4:
                    updateEmployee(scanner, controller);
                    break;

                case 5:
                    deleteEmployee(scanner, controller);
                    break;

                case 6:
                    System.out.println(AppMessages.EXIT_MESSAGE);
                    scanner.close();
                    return;

                default:
                    System.out.println(AppMessages.INVALID_CHOICE);
            }
        }
    }

    private static void showMenu() {
        System.out.println(AppMessages.APP_HEADER);
        System.out.println(AppMessages.MENU);
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(AppMessages.INVALID_NUMBER);
            }
        }
    }

    private static double readDouble(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(AppMessages.INVALID_NUMBER);
            }
        }
    }

    private static void addEmployee(Scanner scanner, EmployeeController controller) {
        System.out.print(AppMessages.ENTER_NAME);
        String name = scanner.nextLine();

        System.out.print(AppMessages.ENTER_DEPARTMENT);
        String department = scanner.nextLine();

        double salary = readDouble(scanner, AppMessages.ENTER_SALARY);

        boolean added = controller.addEmployee(name, department, salary);

        if (added) {
            System.out.println(AppMessages.EMPLOYEE_ADDED);
        } else {
            if (name == null || name.trim().isEmpty()) {
                System.out.println(AppMessages.EMPTY_NAME);
            } else if (department == null || department.trim().isEmpty()) {
                System.out.println(AppMessages.EMPTY_DEPARTMENT);
            } else if (salary < 0) {
                System.out.println(AppMessages.INVALID_SALARY);
            }
        }
    }

    private static void showAllEmployees(EmployeeController controller) {
        List<Employee> employees = controller.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println(AppMessages.NO_EMPLOYEES_FOUND);
            return;
        }

        System.out.println("\n----- Employee List -----");
        for (Employee employee : employees) {
            System.out.println(employee);
        }
    }

    private static void searchEmployeeById(Scanner scanner, EmployeeController controller) {
        int id = readInt(scanner, AppMessages.ENTER_ID);
        Employee employee = controller.findEmployeeById(id);

        if (employee == null) {
            System.out.println(AppMessages.EMPLOYEE_NOT_FOUND);
        } else {
            System.out.println(employee);
        }
    }

    private static void updateEmployee(Scanner scanner, EmployeeController controller) {
        int id = readInt(scanner, AppMessages.ENTER_ID);

        Employee existingEmployee = controller.findEmployeeById(id);
        if (existingEmployee == null) {
            System.out.println(AppMessages.EMPLOYEE_NOT_FOUND);
            return;
        }

        System.out.print(AppMessages.ENTER_UPDATED_NAME);
        String name = scanner.nextLine();

        System.out.print(AppMessages.ENTER_UPDATED_DEPARTMENT);
        String department = scanner.nextLine();

        double salary = readDouble(scanner, AppMessages.ENTER_UPDATED_SALARY);

        boolean updated = controller.updateEmployee(id, name, department, salary);

        if (updated) {
            System.out.println(AppMessages.EMPLOYEE_UPDATED);
        } else {
            if (name == null || name.trim().isEmpty()) {
                System.out.println(AppMessages.EMPTY_NAME);
            } else if (department == null || department.trim().isEmpty()) {
                System.out.println(AppMessages.EMPTY_DEPARTMENT);
            } else if (salary < 0) {
                System.out.println(AppMessages.INVALID_SALARY);
            } else {
                System.out.println(AppMessages.EMPLOYEE_NOT_FOUND);
            }
        }
    }

    private static void deleteEmployee(Scanner scanner, EmployeeController controller) {
        int id = readInt(scanner, AppMessages.ENTER_ID);

        boolean deleted = controller.deleteEmployee(id);

        if (deleted) {
            System.out.println(AppMessages.EMPLOYEE_DELETED);
        } else {
            System.out.println(AppMessages.EMPLOYEE_NOT_FOUND);
        }
    }
}