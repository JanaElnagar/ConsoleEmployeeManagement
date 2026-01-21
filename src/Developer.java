import java.time.LocalDate;

public class Developer extends Employee{

    public Developer(int id, String name, float salary, LocalDate joiningDate, int departmentId) throws DuplicateEmployeeException {
        super(id, name, salary, joiningDate,departmentId);
    }

    @Override
    public void setSalary(float salary) {
        if (salary > 30000){
            super.setSalary(15000);
        }
        else{
            super.setSalary(salary);
        }
    }
}
