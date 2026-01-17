import dao.EmployeeDao;
import model.EmployeeAdd;
import service.EmployeeService;
import util.DbConnection;
import java.sql.*;
import java.time.LocalDate;


public class Main {
    public static void main(String[] args) {
        EmployeeDao  dao = new EmployeeDao();
        Connection  connection = DbConnection.getConnection();
        EmployeeService employeeService = new EmployeeService(dao, connection);
        EmployeeAdd newEmployee = new EmployeeAdd("aman", "new111@gmail.com", "IT", 50000, LocalDate.now());

        if(connection == null){
            System.exit(1);
        }
//        employeeService.addEmployee(newEmployee);
        employeeService.getEmployee(6l);
//        employeeService.deleteEmployee(6l);
//        employeeService.updateEmployeeSalary(6l, 60000.0);

        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
