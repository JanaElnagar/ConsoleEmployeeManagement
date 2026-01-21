import java.io.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.groupingBy;

public class Company {
    private static String companyName;
    private static ArrayList<Department> departments = new ArrayList<Department>();
    private static ArrayList<Employee> employees = new ArrayList<Employee>();

    public static String getCompanyName() {
        return companyName;
    }

    public static void setCompanyName(String companyName) {
        companyName = companyName;
    }

    public static ArrayList<Employee> getEmployees(){
        return employees;
    }

    public static ArrayList<Department> getDepartments() {
        return departments;
    }

    public static void addDepartment(Department dept){
        if (departments.contains(dept)){
            System.out.println("Department already added!");
            return;
        }
        try {
            departments.add(dept);
        } catch (Exception ex){
            System.out.println("An error occured.");
        }
    }

    public static void addEmployee(Employee emp){
        if (employees.contains(emp)){
            System.out.println("Employee already added to comapny!");
            return;
        }
        try {
            employees.add(emp);
        } catch (Exception ex){
            System.out.println("An error occured.");
        }
    }

    public static Employee getEmployeeById(int id){
        return employees.stream().filter(e -> e.getId() == id).findFirst().orElseThrow();
    }

    public static Department getDepartmentById(int id){
        return departments.stream().filter(d -> d.getDepartmentId() == id).findFirst().orElseThrow();
    }

    public static ArrayList<Employee> getEmployeesSortedById(){
        Stream<Employee> employeeStream = employees.stream().sorted(Comparator.comparing(Employee::getId));
        ArrayList<Employee> arrayList = employeeStream.collect(Collectors.toCollection(ArrayList::new));
        return arrayList;
    }

    public static Map<Department, List<Employee>> getEmployeesSortedByDepartment(){
        Map<Department, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        return byDept;
    }

    public static ArrayList<Employee> getAllEmployeesSortedBySalary(){
        Stream<Employee> employeeStream = employees.stream().sorted(Comparator.comparing(Employee::getSalary));
        ArrayList<Employee> arrayList = employeeStream.collect(Collectors.toCollection(ArrayList::new));
        return arrayList;
    }

    public static ArrayList<Employee> getAllEmployeesSortedByJoiningDate(){
        Stream<Employee> employeeStream = employees.stream().sorted(Comparator.comparing(Employee::getJoiningDate));
        ArrayList<Employee> arrayList = employeeStream.collect(Collectors.toCollection(ArrayList::new));
        return arrayList;
    }

    public static Long getTotalSalary(){
        Long sum = employees.stream()
                .mapToLong(e -> (long) e.getSalary())
                .sum();
        return sum;
    }

    public static Map<Department, Double> getAvgDeptSalary(){
        Map<Department, Double> byDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
        return byDept;
    }

    public static Map<Employee, Integer> getEmployeeTenureInYears(){
        return employees.stream()
                .collect(Collectors.toMap(
                        e -> e,
                        e -> Period.between(e.getJoiningDate(),LocalDate.now()).getYears()
                ));
    }

    public static void saveToFile(String filename){
        try (FileOutputStream output = new FileOutputStream(filename)){
            String header = String.format("%s,%s,%s,%6s,%s\n","Id","Name","DepartmentId","Salary","Joining Date");
            output.write(header.getBytes());
            for (Employee emp : employees){
                output.write(emp.listEmployeeData().getBytes());
            }
            System.out.println("File copied successfully.");
        } catch (Exception e) {
            System.out.println("Error handling file.");
        }
    }

    public static void importFromFile(String filename){
        try (BufferedReader br = new BufferedReader(new FileReader(filename))){
            String line;
            if ((line = br.readLine()) != null){
                // header, skip
            }
            while((line = br.readLine()) != null){
                String[] data = line.trim().split(",");
                if (data.length == 5){
                    try{
                        Employee emp = new Employee(Integer.parseInt(data[0]),data[1],Float.valueOf(data[3]),LocalDate.parse(data[4]),Integer.parseInt(data[2]));
                    }
                    catch (DuplicateEmployeeException duplicateEmployeeException){
                        System.out.println("Duplicate employee Id!");
                    }
                    catch (Exception ex){
                        System.out.println("Error parsing employee");
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error handling file.");
        }
    }
}
