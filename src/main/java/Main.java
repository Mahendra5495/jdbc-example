import dao.EmployeeDao;
import enums.MutationResult;
import model.Employee;
import model.EmployeeAdd;
import util.DbConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        EmployeeDao  dao = new EmployeeDao();
        Connection  connection = DbConnection.getConnection();
        EmployeeAdd newEmployee = new EmployeeAdd("aman", "new11@gmail.com", "IT", 50000, LocalDate.now());
        MutationResult inserted = dao.addEmployee(connection, newEmployee);

        if (inserted.equals(MutationResult.SUCCESS)) {
            System.out.println("Employee added successfully");
        } else if (inserted.equals(MutationResult.DUPLICATE)) {
            System.out.println("Duplicate email found");
        }
//        Optional<Employee> employee = dao.getEmployeeById(connection, 1L);
//        if (employee.isPresent()) {
//            System.out.println(employee);
//        }else{
//            System.out.println("Employee not found");
//        }


//        MutationResult deleted = dao.softDeleteEmployee(connection, 5l);
//        if(deleted.equals(MutationResult.SUCCESS)){
//            System.out.println("Employee deleted successfully");
//        }else if(deleted.equals(MutationResult.FAILED)) {
//            System.out.println("Failed to delete employee");
//        }else{
//            System.out.println("Employee not found");
//        }

        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
