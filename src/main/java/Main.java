import dao.EmployeeDao;
import model.EmployeeAdd;
import util.DbConnection;
import java.sql.*;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        EmployeeDao  dao = new EmployeeDao();
        Connection  connection = DbConnection.getConnection();
        EmployeeAdd newEmployee = new EmployeeAdd("john 1", "new1@gmail.com", "HR", 50000, LocalDate.now());
        boolean inserted = dao.addEmployee(connection, newEmployee);

        if (inserted) {
            System.out.println("Employee added successfully");
        }

        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
