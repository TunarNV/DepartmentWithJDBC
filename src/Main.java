import department_task.dao.DepartmentDAO;
import department_task.dao.EmployeeDAO;

public class Main {
    public static void main(String[] args) {
        EmployeeDAO empDao = new EmployeeDAO();
        DepartmentDAO depDao = new DepartmentDAO();
//
//        System.out.println("1) Employee → Department:");
//        empDao.getEmployeesWithDepartment().forEach(System.out::println);

        System.out.println("\n2) Employee LEFT JOIN Department:");
        empDao.getEmployeesWithOrWithoutDepartment().forEach(System.out::println);

  //      System.out.println("\n3) Departments WITHOUT employees:");
  //      depDao.getDepartmentsWithoutEmployees().forEach(System.out::println);
    }
}