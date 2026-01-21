import java.time.LocalDate;

public class Manager extends Employee{

    public Manager(int id, String name, float salary, LocalDate joiningDate, int departmentId) throws DuplicateEmployeeException {
        super(id, name, salary, joiningDate, departmentId);
    }
    @Override
    public void setSalary(float salary) {
        if (salary < 20000){
            super.setSalary(20000);
        }
        else{
            super.setSalary(salary);
        }
    }
}
