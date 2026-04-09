public class AppMessages {

    public static final String APP_HEADER = "\n===== EMPLOYEE MANAGEMENT SYSTEM =====";
    public static final String MENU =
            "1. Add Employee\n" +
                    "2. Show All Employees\n" +
                    "3. Search Employee By ID\n" +
                    "4. Update Employee\n" +
                    "5. Delete Employee\n" +
                    "6. Exit";

    public static final String ENTER_CHOICE = "Enter your choice: ";
    public static final String ENTER_ID = "Enter employee ID: ";
    public static final String ENTER_NAME = "Enter employee name: ";
    public static final String ENTER_DEPARTMENT = "Enter employee department: ";
    public static final String ENTER_SALARY = "Enter employee salary: ";

    public static final String ENTER_UPDATED_NAME = "Enter new name: ";
    public static final String ENTER_UPDATED_DEPARTMENT = "Enter new department: ";
    public static final String ENTER_UPDATED_SALARY = "Enter new salary: ";

    public static final String EMPLOYEE_ADDED = "Employee added successfully.";
    public static final String EMPLOYEE_UPDATED = "Employee updated successfully.";
    public static final String EMPLOYEE_DELETED = "Employee deleted successfully.";
    public static final String EMPLOYEE_NOT_FOUND = "Employee not found.";
    public static final String NO_EMPLOYEES_FOUND = "No employees found.";

    public static final String INVALID_CHOICE = "Invalid choice. Please select a valid option.";
    public static final String INVALID_NUMBER = "Invalid input. Please enter a valid number.";
    public static final String INVALID_SALARY = "Salary must be greater than or equal to 0.";
    public static final String EMPTY_NAME = "Employee name cannot be empty.";
    public static final String EMPTY_DEPARTMENT = "Employee department cannot be empty.";

    public static final String FILE_SAVE_ERROR = "Could not save employees to file.";
    public static final String FILE_LOAD_ERROR = "Could not load employees from file.";

    public static final String EXIT_MESSAGE = "Exiting Employee Management System. Goodbye!";

    private AppMessages() {
    }
}