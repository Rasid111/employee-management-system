import models.Employee;
import models.SortType;
import repositories.EmployeeArrayListRepository;
import repositories.EmployeeHashMapRepository;
import services.EmployeeService;

void main() {
    // var service = new EmployeeService(new EmployeeHashMapRepository());
    var service = new EmployeeService(new EmployeeArrayListRepository());
    Scanner sc = new Scanner(System.in);
    boolean exit = false;

    while (!exit) {
        try {

        System.out.print("""
                1. Add employee
                2. Remove employee
                3. Show all employees
                4. Sort employees
                6. Salary analytics
                
                0. Exit
                """);
        var option = sc.nextInt();

        switch (option) {
            case 0: {
                exit = true;
                break;
            }
            case 1: {
                System.out.print("Enter employee's id: ");
                int id = sc.nextInt();
                System.out.print("Enter employee name: ");
                String name = sc.next();
                System.out.print("Enter department name: ");
                String department = sc.next();
                System.out.print("Enter employee salary: ");
                double salary = sc.nextDouble();

                service.addEmployee(id, name, department, salary);
                break;
            }
            case 2: {
                System.out.print("Enter employee id: ");
                int id = sc.nextInt();

                service.deleteEmployee(id);
                break;
            }
            case 3: {
                service.printEmployees();
                break;
            }
            case 4: {
                System.out.print("""
                Sort by:
                1. Name
                2. Salary
                3. Department then name
                
                """);
                int type = sc.nextInt();
                switch (type) {
                    case 1:
                        service.sortEmployees(SortType.BY_NAME);
                        break;
                    case 2:
                        service.sortEmployees(SortType.BY_SALARY);
                        break;
                    case 3:
                        service.sortEmployees(SortType.BY_DEPARTMENT_THEN_NAME);
                        break;
                }
                break;
            }
            case 5: {
                System.out.print("""
                Search by:
                1. Name
                2. Id
               
                """);

                int searchParam = sc.nextInt();
                switch (searchParam) {
                    case 1:
                        System.out.print("Enter employee name: ");
                        String name = sc.next();
                        service.printEmployee(name);
                        break;
                    case 2:
                        System.out.print("Enter employee's id: ");
                        int id = sc.nextInt();
                        service.printEmployee(id);
                        break;
                }
                break;
            }
            case 6: {
                service.salaryAnalytics();
                break;
            }
        }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }
    }
}