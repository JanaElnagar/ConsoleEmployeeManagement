import java.time.LocalDate;
import java.util.NoSuchElementException;

public class Employee {
    private int id;
    private String name;
    private float salary;
    private LocalDate joiningDate;
    private Department department;


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        try{
            if (salary < 1000 || salary > 100000){
                System.out.println("Invalid salary range!");
                return;
            } else{
                this.salary = salary;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
        this.department.addEmployee(this);
    }

    public Employee(int id, String name, float salary, LocalDate joiningDate, int departmentId) throws DuplicateEmployeeException{
        try {
            if(Company.getEmployeeById(id) != null)
                throw new DuplicateEmployeeException();
        }
        catch (NoSuchElementException ex){
            // employee doesnt exist, proceed
        }
        try{
            this.setDepartment(Company.getDepartmentById(departmentId));
        }
        catch (NoSuchElementException ex){
            System.out.println("Department doesn't exist!");
            return;
        }
        try{
            this.id = id;
            this.name = name;
            this.salary = salary;
            this.joiningDate = joiningDate;
        }
        catch (Exception ex){
            System.out.println("Invalid data!");
            return;
        }
    }

    public String listEmployeeData(){
//        String formatString = "%-5d \t %-15s \t %-15s \t %8.2f \t %15s\n";
        String formatString = "%d,%s,%s,%.2f,%s\n";
        String employeeString = String.format(formatString, this.getId(),this.getName(),this.getDepartment().getDepartmentId(),this.getSalary(),this.getJoiningDate());
        return employeeString;
    }


}
