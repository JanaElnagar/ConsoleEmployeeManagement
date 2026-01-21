import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Department {

    // Departments must maintain collections of employees. Implement operations to add, remove, and
    // retrieve employees. Prevent invalid or duplicate operations
    private int departmentId;
    private static int idCounter = 0;
    private String departmentName;
    private ArrayList<Employee> employees;

    public Department(String name) {
        this.departmentId = ++idCounter;
        this.employees = new ArrayList<Employee>();
        this.departmentName = name;
        Company.addDepartment(this);
    }

    public int getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public ArrayList<Employee> getEmployees(){
        return this.employees;
    }

    public void addEmployee(Employee emp){
        if (this.employees.contains(emp)){
            System.out.println("Employee already added to department!");
            return;
        }
        try {
            this.employees.add(emp);
            emp.setDepartment(this);
            if (!Company.getEmployees().contains(emp)){
                Company.addEmployee(emp);
            }
        } catch (Exception ex){
            System.out.println("An error occured.");
        }
    }

    public void removeEmployee(Employee emp){
        if(employees.contains(emp)){
            try{
                this.employees.remove(emp);
            }
            catch (Exception ex){
                System.out.println("Error removing employee");
            }
        }
        else {
            System.out.println("Employee does not exist!");
        }
    }

    public void removeEmployeeById(int id){
        for (Employee e : employees){
            if (e.getId() == id){
                this.employees.remove(e);
                return;
            }
        }
    }

    public ArrayList<Employee> getEmployeesSortedById(){
        Stream<Employee> employeeStream = employees.stream().sorted(Comparator.comparing(Employee::getId));
        ArrayList<Employee> arrayList = employeeStream.collect(Collectors.toCollection(ArrayList::new));
        return arrayList;
    }

    public ArrayList<Employee> getEmployeesSortedBySalary(){
        Stream<Employee> employeeStream = employees.stream().sorted(Comparator.comparing(Employee::getSalary));
        ArrayList<Employee> arrayList = employeeStream.collect(Collectors.toCollection(ArrayList::new));
        return arrayList;
    }

    public ArrayList<Employee> getEmployeesSortedByJoiningDate(){
        Stream<Employee> employeeStream = employees.stream().sorted(Comparator.comparing(Employee::getJoiningDate));
        ArrayList<Employee> arrayList = employeeStream.collect(Collectors.toCollection(ArrayList::new));
        return arrayList;
    }
}
