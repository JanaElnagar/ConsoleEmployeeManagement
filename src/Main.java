import static java.lang.System.exit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Department dept1 = new Department("Accounting");
    Department dept2 = new Department("Sales");

//    Company.importFromFile("employees.txt");

    while(true){
        System.out.println("----------------------------------------------------------------");
        System.out.println("What would you like to do? enter a digit from 1-10");
        System.out.println("1- List all employees sorted by Id");
        System.out.println("2- List all employees sorted by Salary");
        System.out.println("3- List all employees sorted by Joining date");
        System.out.println("4- List all employees sorted by Department");
        System.out.println("5- Average Salary per department");
        System.out.println("6- Total company salaries");
        System.out.println("7- Employee tenure in years");
        System.out.println("8- Save to file");
        System.out.println("9- Load from file");
        System.out.println("10- Exit");
        System.out.println("----------------------------------------------------------------");
        Scanner scanner = new Scanner(System.in);
        int option = scanner.nextInt();

        switch (option){
            case 1:
                ArrayList<Employee> sortedById = Company.getEmployeesSortedById();
                System.out.println("EMPLOYEES SORTED BY ID");
                System.out.println("Id,Name,DepartmentId,Salary,Joining Date");
                for (Employee emp : sortedById){
                    System.out.print(emp.listEmployeeData());
                }
                break;
            case 2:
                ArrayList<Employee> sortedBySalary = Company.getAllEmployeesSortedBySalary();
                System.out.println("EMPLOYEES SORTED BY SALARY");
                System.out.println("Id,Name,DepartmentId,Salary,Joining Date");
                for (Employee emp : sortedBySalary){
                    System.out.print(emp.listEmployeeData());
                }
                break;
            case 3:
                ArrayList<Employee> sortedByDate = Company.getAllEmployeesSortedByJoiningDate();
                System.out.println("EMPLOYEES SORTED BY JOINING DATE");
                System.out.println("Id,Name,DepartmentId,Salary,Joining Date");
                for (Employee emp : sortedByDate){
                    System.out.print(emp.listEmployeeData());
                }
                break;
            case 4:
                Map<Department, List<Employee>> sortedByDept = Company.getEmployeesSortedByDepartment();
                System.out.println("SORTED BY DEPARTMENT");
                sortedByDept.forEach((dept, emps)->{
                    System.out.println("------------------");
                    System.out.println("Department: " + dept.getDepartmentName());
                    System.out.println("Employees:");
                    for(Employee e : emps){
                        System.out.print(e.listEmployeeData());
                    }
                });
                break;
            case 5:
                Map<Department, Double> avgSalaryByDept = Company.getAvgDeptSalary();
                System.out.println("AVERAGE SALARY PER DEPARTMENT");
                avgSalaryByDept.forEach((dept, avgSalary)->{
                    System.out.printf("Department: %-20s \t\t Salary: %8.2f\n",dept.getDepartmentName(),avgSalary);
                });
                break;
            case 6:
                System.out.println("Total Company Salaries: "+ Company.getTotalSalary());
                break;
            case 7:
                Map<Employee, Integer> empTenure = Company.getEmployeeTenureInYears();
                System.out.println("EMPLOYEE TENURE IN YEARS");
                empTenure.forEach((emp,tenure)->{
                    System.out.printf("Name: %-20s \t\t Tenure: %4d\n",emp.getName(), tenure);
                });
                break;
            case 8:
                System.out.print("Enter filename: ");
                scanner.nextLine();
                String filename = scanner.nextLine();
                Company.saveToFile(filename);
                break;
            case 9:
                System.out.print("Enter filename: ");
                scanner.nextLine();
                filename = scanner.nextLine();
                Company.importFromFile(filename);
                break;
            case 10:
                exit(0);
            default:
                System.out.println("Invalid option!");
                break;

        }

    }




}
