import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private final String fileName;

    public FileManager(String fileName) {
        this.fileName = fileName;
    }

    // Save all employees to file
    //this function is getting list of employees object and trying to enter
    //them in the file
    //
    public void saveEmployees(List<Employee> employees) {
        //open file for writing
        //opening fileName, using bufferwriter for fastwriting , overwrites file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            //loop through each object[emp1,emp2,emp3...]
            for (Employee emp : employees) {
                writer.write(emp.toFileFormat());//calling this function from employee model
                //that storing obj in comma separated file formate
                writer.newLine();//adding end of line or new line after adding obj in file
            }

        } catch (IOException e) {
            System.out.println(AppMessages.FILE_SAVE_ERROR);
        }
    }

    // Load employees from file
    public List<Employee> loadEmployees() {


        //loading the list of employee and storing them in list
        List<Employee> employees = new ArrayList<>();

        File file = new File(fileName);

        // if file does not exist, return empty list
        if (!file.exists()) {
            return employees;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    employees.add(Employee.fromFileFormat(line));
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println(AppMessages.FILE_LOAD_ERROR);
        }

        return employees;
    }
}