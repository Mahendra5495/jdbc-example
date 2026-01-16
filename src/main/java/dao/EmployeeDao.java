package dao;

import model.EmployeeAdd;

import java.math.BigDecimal;
import java.sql.*;

public class EmployeeDao {
    public boolean addEmployee(Connection connection, EmployeeAdd employee) {
        String checkDuplicateEmailQuery = "SELECT 1 FROM employees WHERE email = ?";
        try(PreparedStatement statement = connection.prepareStatement(checkDuplicateEmailQuery)){
            statement.setString(1, employee.getEmail());
            ResultSet exists = statement.executeQuery();
            if(exists.next()){
                System.out.println("Duplicate email found");
                return false;
            }
        }catch (SQLException e){
            System.err.println(e.getMessage());
            return false;
        }
        String insertDataQuery = "INSERT INTO employees (name, email, department, salary, joining_date) VALUES (?, ?, ?, ?, ?);";
        try (PreparedStatement statement = connection.prepareStatement(insertDataQuery)) {
            statement.setString(1, employee.getName());
            statement.setString(2, employee.getEmail());
            statement.setString(3, employee.getDepartment());
            statement.setBigDecimal(4, BigDecimal.valueOf(employee.getSalary()));
            statement.setDate(5, Date.valueOf(employee.getJoiningDate()));
            int x = statement.executeUpdate();
            return x > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
